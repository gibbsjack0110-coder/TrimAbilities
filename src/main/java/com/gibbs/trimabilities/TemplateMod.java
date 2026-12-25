package com.gibbs.trimabilities;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.equipment.trim.TrimMaterials;

public class TemplateMod implements ModInitializer {

    @Override
    public void onInitialize() {
        TrimConfig.load();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            TrimCommand.register(dispatcher)
        );

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            // Check twice per second instead of every tick
            if (server.getTickCount() % 10 != 0) return;

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                var trims = TrimHelper.getTrims(player);
                if (trims.isEmpty()) continue;

                if (TrimConfig.INSTANCE.isEnabled("netherite") && trims.contains(TrimMaterials.NETHERITE)) {
                    player.addEffect(new MobEffectInstance(
                        MobEffects.STRENGTH, 40, 0, true, false, true));
                }

                if (TrimConfig.INSTANCE.isEnabled("redstone") && trims.contains(TrimMaterials.REDSTONE)) {
                    player.addEffect(new MobEffectInstance(
                        MobEffects.SPEED, 40, 0, true, false, true));
                }

                if (TrimConfig.INSTANCE.isEnabled("amethyst") && trims.contains(TrimMaterials.AMETHYST)) {
                    // 240 ticks prevents flickering
                    player.addEffect(new MobEffectInstance(
                        MobEffects.NIGHT_VISION, 240, 0, true, false, true));
                }
            }
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            if (!TrimConfig.INSTANCE.showStartupTitle) return;

        
            player.connection.send(new ClientboundSetTitlesAnimationPacket(10, 60, 20));
            player.connection.send(new ClientboundSetTitleTextPacket(
                Component.literal("TrimAbilities").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
            ));
            player.connection.send(new ClientboundSetSubtitleTextPacket(
                Component.literal("By Gibbs Jackson").withStyle(ChatFormatting.YELLOW)
            ));

            // XP pickup "chink" sound
            player.level().playSound(
                null,
                player.getX(), player.getY(), player.getZ(),
                SoundEvents.EXPERIENCE_ORB_PICKUP,
                SoundSource.PLAYERS,
                1.0f,
                1.0f
            );
        });
    }
}