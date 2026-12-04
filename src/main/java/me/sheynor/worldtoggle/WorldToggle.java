package me.sheynor.worldtoggle;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.server.permission.events.PermissionGatherEvent;

@Mod(WorldToggle.MODID)
public class WorldToggle {
    public static final String MODID = "worldtoggle";

    public WorldToggle(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);

        NeoForge.EVENT_BUS.addListener(PermissionGatherEvent.Nodes.class, event -> event.addNodes(Permissions.ADMIN));
        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class, event -> ToggleCommand.register(event.getDispatcher()));
        NeoForge.EVENT_BUS.addListener(EntityTravelToDimensionEvent.class, Gate::onTravel);
        NeoForge.EVENT_BUS.addListener(PlayerTickEvent.Post.class, NoElytraInEnd::onPlayerTick);
    }
}
