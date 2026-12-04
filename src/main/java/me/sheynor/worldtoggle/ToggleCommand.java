package me.sheynor.worldtoggle;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;

/** /worldtoggle <nether|end|status> [on|off] — without on/off the dimension is toggled. */
final class ToggleCommand {
    private ToggleCommand() {}

    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("worldtoggle")
                .requires(Permissions::canToggle)
                .executes(ToggleCommand::status)
                .then(Commands.literal("status").executes(ToggleCommand::status))
                .then(dimension("nether", Gate.Dim.NETHER))
                .then(dimension("end", Gate.Dim.END)));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> dimension(String name, Gate.Dim dim) {
        return Commands.literal(name)
                .executes(ctx -> set(ctx, dim, null))
                .then(Commands.literal("on").executes(ctx -> set(ctx, dim, true)))
                .then(Commands.literal("off").executes(ctx -> set(ctx, dim, false)));
    }

    private static int status(CommandContext<CommandSourceStack> ctx) {
        Gate gate = Gate.get(ctx.getSource().getServer());
        ctx.getSource().sendSuccess(() -> Component.literal(Messages.status(gate)), false);
        return 1;
    }

    private static int set(CommandContext<CommandSourceStack> ctx, Gate.Dim dim, Boolean enabled) {
        MinecraftServer server = ctx.getSource().getServer();
        Gate gate = Gate.get(server);
        boolean value = enabled != null ? enabled : !gate.isEnabled(dim);
        gate.set(dim, value);
        server.getPlayerList().broadcastSystemMessage(
                Component.literal(Messages.changed(dim, value)).withStyle(value ? ChatFormatting.GOLD : ChatFormatting.RED), false);
        return 1;
    }
}
