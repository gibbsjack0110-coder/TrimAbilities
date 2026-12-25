package com.gibbs.trimabilities;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class TrimCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("trimabilities")
            .then(Commands.literal("active")
                .executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var trims = TrimHelper.getTrims(player);
                    if (trims.isEmpty()) {
                        ctx.getSource().sendSuccess(() ->
                            Component.literal("No armor trims currently equipped.")
                                .withStyle(ChatFormatting.GRAY), false);
                        return 1;
                    }
                    StringBuilder list = new StringBuilder("Active trims: ");
                   trims.forEach(key -> list.append(key.identifier().getPath()).append(", "));
                    String text = list.substring(0, list.length() - 2);
                    ctx.getSource().sendSuccess(() ->
                        Component.literal(text).withStyle(ChatFormatting.GREEN), false);
                    return 1;
                }))
            .then(Commands.literal("reload")
                .executes(ctx -> {
                    TrimConfig.load();
                    ctx.getSource().sendSuccess(() ->
                        Component.literal("TrimAbilities config reloaded!")
                            .withStyle(ChatFormatting.GOLD), false);
                    return 1;
                }))
            .then(Commands.literal("toggle")
                .then(Commands.argument("trim", StringArgumentType.word())
                    .executes(ctx -> {
                        String trim = StringArgumentType.getString(ctx, "trim").toLowerCase();
                        if (!TrimConfig.INSTANCE.enabledTrims.containsKey(trim)) {
                            ctx.getSource().sendFailure(
                                Component.literal("Unknown trim: " + trim));
                            return 0;
                        }
                        boolean current = TrimConfig.INSTANCE.enabledTrims.get(trim);
                        TrimConfig.INSTANCE.enabledTrims.put(trim, !current);
                        TrimConfig.save();
                        String status = !current ? "enabled" : "disabled";
                        ctx.getSource().sendSuccess(() ->
                            Component.literal(trim + " trim is now " + status + ".")
                                .withStyle(!current ? ChatFormatting.GREEN : ChatFormatting.RED), false);
                        return 1;
                    })))
        );
    }
}