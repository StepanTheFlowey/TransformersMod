package fiskfille.tf.common.tick;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.ClientTickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent;
import cpw.mods.fml.common.gameevent.TickEvent.RenderTickEvent;
import fiskfille.tf.TFReflection;
import fiskfille.tf.client.keybinds.TFKeyBinds;
import fiskfille.tf.client.render.entity.EntityRendererTF;
import fiskfille.tf.common.data.TFData;
import fiskfille.tf.common.data.tile.TileData;
import fiskfille.tf.common.item.ItemCSD.DimensionalCoords;
import fiskfille.tf.common.proxy.ClientProxy;
import fiskfille.tf.common.transformer.base.Transformer;
import fiskfille.tf.config.TFConfig;
import fiskfille.tf.helper.TFHelper;
import fiskfille.tf.helper.TFRenderHelper;
import fiskfille.tf.helper.TFTileHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.MovementInputFromOptions;

import java.util.List;
import java.util.Map;

public final class ClientTickHandler {
	private final Minecraft mc = Minecraft.getMinecraft();

	private EntityRenderer renderer, prevRenderer;
	public static float renderTick;

	@SubscribeEvent
	public void onPlayerTick(final PlayerTickEvent event) {
		final EntityPlayer player = event.player;
		final Transformer transformer = TFHelper.getTransformer(player);
		final float transformationTimer = TFHelper.getTransformationTimer(player);
		final int altMode = TFData.ALT_MODE.get(player);

		if(event.phase == TickEvent.Phase.END) {
			if(transformer != null) {
				if(transformationTimer >= 0.5F) {
					transformer.updateMovement(player, altMode);

					if(TFData.BOOSTING.get(player) && TFData.NITRO.get(player) > 0) {
						if(TFHelper.isFullyTransformed(player)) {
							transformer.doNitroParticles(player, altMode);
						}
					}
				}

				if(player == mc.thePlayer) {
					if(transformer.overrideFirstPerson(player, altMode)) {
						final GameSettings gameSettings = mc.gameSettings;

						if(transformationTimer >= 0.5F) {
							if(TFKeyBinds.keyBindingViewFront.getIsKeyPressed() && mc.currentScreen == null) {
								gameSettings.thirdPersonView = 2;
							}
							else if(TFKeyBinds.keyBindingVehicleFirstPerson.getIsKeyPressed()) {
								gameSettings.thirdPersonView = 0;
							}
							else {
								gameSettings.thirdPersonView = 1;
							}
						}

						boolean useNitro = false;
						if(transformationTimer >= 0.5F && transformer.canUseNitro(player, altMode)) {
							useNitro = gameSettings.keyBindForward.getIsKeyPressed() && (gameSettings.keyBindSprint.getIsKeyPressed());
						}

						TFData.BOOSTING.set(player, useNitro);

						if(TFData.TRANSFORM_PROGRESS.get(player) == 0 && TFData.PREV_TRANSFORM_PROGRESS.get(player) > 0) {
							if(TFConfig.firstPersonAfterTransformation) {
								gameSettings.thirdPersonView = 0;
							}
						}
					}
				}
			}
		}
	}

	@SubscribeEvent
	public void onClientTick(final ClientTickEvent event) {
		if(event.phase == TickEvent.Phase.START) {
			if(mc.theWorld != null) {
				for(final EntityPlayer player : (List<EntityPlayer>) mc.theWorld.playerEntities) {
					TFRenderHelper.updateMotionY(player);
				}

				if(mc.theWorld.isRemote && !mc.isGamePaused()) {
					for(final Map.Entry<DimensionalCoords, TileData> e : TFTileHelper.getTileData().entrySet()) {
						e.getValue().clientTick();
					}
				}

				if(ClientProxy.fakePlayer == null || ClientProxy.fakePlayer.worldObj != mc.theWorld) {
					if(mc.playerController != null) {
						ClientProxy.fakePlayer = mc.playerController.func_147493_a(mc.theWorld, new StatFileWriter());
						ClientProxy.fakePlayer.movementInput = new MovementInputFromOptions(mc.gameSettings);
					}
				}
				else {
					ClientProxy.fakePlayer.ticksExisted += 1;
				}
			}
		}
	}

	@SubscribeEvent
	public void onRenderTick(final RenderTickEvent event) {
		renderTick = event.renderTickTime;

		if(mc.theWorld != null) {
			if(event.phase == TickEvent.Phase.START) {
				if(TFRenderHelper.shouldOverrideView(mc.thePlayer)) {
					if(renderer == null) {
						renderer = new EntityRendererTF(mc);
					}

					if(mc.entityRenderer != renderer) {
						prevRenderer = mc.entityRenderer;
						mc.entityRenderer = renderer;
					}
				}
				else if(prevRenderer != null && mc.entityRenderer == renderer) {
					mc.entityRenderer = prevRenderer;
				}
			}

			if(mc.thePlayer != null) {
				final EntityPlayer player = mc.thePlayer;
				final Transformer transformer = TFHelper.getTransformer(player);

				if(TFRenderHelper.shouldOverrideThirdPersonDistance(player)) {
					if(transformer != null) {
						final float thirdPersonDistance;

						final int altMode = TFData.ALT_MODE.get(player);
						if(transformer.canZoom(player) && TFHelper.isFullyTransformed(player) && TFKeyBinds.keyBindingZoom.getIsKeyPressed() && !TFKeyBinds.keyBindingViewFront.getIsKeyPressed()) {
							thirdPersonDistance = transformer.getZoomAmount(player, altMode);
						}
						else {
							thirdPersonDistance = transformer.getThirdPersonDistance(player, altMode);
						}

						TFReflection.setField(TFReflection.thirdPersonDistanceField, mc.entityRenderer, thirdPersonDistance);
					}
				}
			}
		}
	}
}
