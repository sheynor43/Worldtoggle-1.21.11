package me.sheynor.worldtoggle;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/** Takes elytra (any chest item that can glide) off players in the End once a second. */
final class NoElytraInEnd {
    private NoElytraInEnd() {}

    static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % 20 != 0
                || player.level().dimension() != Level.END || !Config.NO_ELYTRA_IN_END.getAsBoolean()
                || player.isCreative() || player.isSpectator()) {
            return;
        }
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.isEmpty() || !chest.has(DataComponents.GLIDER)) {
            return;
        }
        player.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
        if (player.getInventory().add(chest)) {
            player.sendSystemMessage(Component.literal(Messages.elytraRemoved()).withStyle(ChatFormatting.RED));
        } else {
            player.drop(chest, false);
            player.sendSystemMessage(Component.literal(Messages.elytraDropped()).withStyle(ChatFormatting.RED));
        }
    }
}
