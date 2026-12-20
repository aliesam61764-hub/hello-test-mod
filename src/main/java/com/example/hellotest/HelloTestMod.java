package com.example.hellotest;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HelloTestMod implements ModInitializer {
    public static final String MOD_ID = "hello_test_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("[HelloTestMod] Test mod loaded successfully on Minecraft 26.2!");

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            handler.player.sendSystemMessage(
                Component.literal("§a[HelloTestMod] §fأهلاً بيك! المود التجريبي اشتغل بنجاح ✅")
            );
            LOGGER.info("[HelloTestMod] Welcomed player: {}", handler.player.getName().getString());
        });
    }
}
