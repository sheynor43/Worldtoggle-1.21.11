package me.sheynor.worldtoggle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;

/** Which dimensions are enabled. Stored in world/data/worldtoggle_state.dat. */
public final class Gate extends SavedData {
    private static final Codec<Gate> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.fieldOf("nether").forGetter(g -> g.nether),
            Codec.BOOL.fieldOf("end").forGetter(g -> g.end)
    ).apply(instance, Gate::new));

    private static final SavedDataType<Gate> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(WorldToggle.MODID, "state"), Gate::new, CODEC, null);

    private boolean nether;
    private boolean end;

    public Gate() {
        this(Config.NETHER_ENABLED_BY_DEFAULT.getAsBoolean(), Config.END_ENABLED_BY_DEFAULT.getAsBoolean());
    }

    private Gate(boolean nether, boolean end) {
        this.nether = nether;
        this.end = end;
    }

    static Gate get(MinecraftServer server) {
        return server.getDataStorage().computeIfAbsent(TYPE);
    }

    boolean isEnabled(Dim dim) {
        return dim == Dim.NETHER ? nether : end;
    }

    void set(Dim dim, boolean enabled) {
        if (dim == Dim.NETHER) {
            nether = enabled;
        } else {
            end = enabled;
        }
        setDirty();
    }

    static void onTravel(EntityTravelToDimensionEvent event) {
        MinecraftServer server = event.getEntity().level().getServer();
        Dim dim = Dim.of(event.getDimension());
        if (server == null || dim == null || get(server).isEnabled(dim)) {
            return;
        }
        if (event.getEntity() instanceof ServerPlayer player && player.isCreative() && Config.CREATIVE_BYPASS.getAsBoolean()) {
            return;
        }
        event.setCanceled(true);
        if (event.getEntity() instanceof ServerPlayer player) {
            player.sendOverlayMessage(Component.literal(Messages.blocked(dim)).withStyle(ChatFormatting.RED));
        }
    }

    enum Dim {
        NETHER, END;

        static Dim of(ResourceKey<Level> key) {
            if (key == Level.NETHER) {
                return NETHER;
            }
            if (key == Level.END) {
                return END;
            }
            return null;
        }
    }
}
