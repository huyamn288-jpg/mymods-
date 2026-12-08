package com.example.client;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class ExampleModClient implements ClientModInitializer {

	private static final KeyMapping.Category CATEGORY =
			KeyMapping.Category.register(Identifier.fromNamespaceAndPath("fly-mod", "keys"));

	private static final KeyMapping TOGGLE_FLY = KeyMappingHelper.registerKeyMapping(
			new KeyMapping("key.fly-mod.toggle_fly", InputConstants.Type.KEYSYM, InputConstants.KEY_F, CATEGORY)
	);

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (TOGGLE_FLY.consumeClick()) {
				Player player = client.player;
				if (player == null) continue;

				var abilities = player.getAbilities();
				abilities.mayfly = !abilities.mayfly;
				if (!abilities.mayfly) {
					abilities.flying = false;
				}
				player.onUpdateAbilities();
			}
		});
	}
}
