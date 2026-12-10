package fiskfille.tf.helper;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.Action;

import org.lwjgl.input.Mouse;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import fiskfille.tf.common.data.TFData;
import fiskfille.tf.common.network.MessageLaserShoot;
import fiskfille.tf.common.network.MessageVehicleShoot;
import fiskfille.tf.common.network.base.TFNetworkManager;
import fiskfille.tf.common.transformer.TransformerVurp;
import fiskfille.tf.common.transformer.base.Transformer;

public final class TFShootManager {
	public static int shootCooldown;
	public static int shotsLeft = 4;
	public static int laserCharge;
	public static boolean laserFilling;
	public static boolean reloading;

	@SubscribeEvent
	public void onLivingUpdate(final LivingUpdateEvent event) {
		if(event.entity instanceof EntityPlayer) {
			final EntityPlayer player = (EntityPlayer) event.entity;

			if(event.entity.worldObj.isRemote) {
				final int altMode = TFData.ALT_MODE.get(player);
				final boolean isTransformed = altMode != -1;

				if(player == Minecraft.getMinecraft().thePlayer) {
					final Transformer transformer = TFHelper.getTransformer(player);

					if(laserFilling) {
						final int max = 50;

						if(laserCharge < max) {
							laserCharge += 1;
						}
						else {
							laserFilling = false;
							laserCharge = max;
						}
					}

					if(transformer != null) {
						if(shootCooldown > 0) {
							shootCooldown--;
						}

						final Item ammo = transformer.getShootItem(altMode);

						if(ammo != null) {
							final int ammoCount = getShotsLeft(player, transformer, ammo, altMode);

							if(isTransformed) {
								if(reloading && shootCooldown <= 0) {
									shotsLeft = ammoCount;
									reloading = false;
								}
							}
							else if(shotsLeft > ammoCount) {
								shotsLeft = ammoCount;
							}
						}
					}
				}

				final Transformer transformer = TFHelper.getTransformer(player);

				if(Mouse.isButtonDown(1)) {
					if(transformer != null && isTransformed) {
						if(transformer.canShoot(player, altMode) && transformer.hasRapidFire(altMode) && player.ticksExisted % 2 == 0) {
							stealthForceShoot(transformer, player, altMode);
						}
					}
				}
			}
		}
	}

	private static int getShotsLeft(final EntityPlayer player, final Transformer transformer, final Item shootItem, final int altMode) {
		final int maxAmmo = transformer.getShots(altMode);
		int ammoCount;

		if(player.capabilities.isCreativeMode) {
			ammoCount = maxAmmo;
		}
		else {
			ammoCount = getAmountOf(shootItem, player);
		}

		if(ammoCount > maxAmmo) {
			ammoCount = maxAmmo;
		}

		if(shotsLeft > ammoCount) {
			shotsLeft = ammoCount;
		}

		return ammoCount;
	}

	private static int getAmountOf(final Item item, final EntityPlayer player) {
		int amount = 0;
		final InventoryPlayer inventory = player.inventory;

		for(final ItemStack stack : inventory.mainInventory) {
			if(stack != null) {
				if(stack.getItem() == item) {
					amount += stack.stackSize;
				}
			}
		}

		return amount;
	}

	@SubscribeEvent
	public void onPlayerInteract(final PlayerInteractEvent event) {
		final EntityPlayer player = event.entityPlayer;
		final Transformer transformer = TFHelper.getTransformer(player);
		final Action action = event.action;

		if(action == PlayerInteractEvent.Action.RIGHT_CLICK_AIR || action == PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK) {
			final int altMode = TFData.ALT_MODE.get(player);
			final boolean isTransformed = altMode != -1;

			if(transformer != null && isTransformed) {
				if(transformer.canShoot(player, altMode) && !transformer.hasRapidFire(altMode) && player.worldObj.isRemote) {
					stealthForceShoot(transformer, player, altMode);
					event.setCanceled(true);
				}
			}
		}
	}

	private static void stealthForceShoot(final Transformer transformer, final EntityPlayer player, final int altMode) {
		if(player == Minecraft.getMinecraft().thePlayer) {
			if(transformer instanceof TransformerVurp) {
				if(transformer.canShoot(player, altMode)) {
					if(!laserFilling && laserCharge > 0) {
						laserCharge -= 5;
						player.playSound("random.fizz", 1, 2F);
						TFNetworkManager.networkWrapper.sendToServer(new MessageLaserShoot(player, false));
					}
					else {
						if(!laserFilling && (player.inventory.hasItem(transformer.getShootItem(altMode)) || player.capabilities.isCreativeMode)) {
							TFNetworkManager.networkWrapper.sendToServer(new MessageLaserShoot(player, true));
							laserFilling = true;
						}
					}
				}
			}
			else {
				if(shotsLeft > 0) {
					if(shootCooldown <= 0) {
						if(transformer.canShoot(player, altMode)) {
							final Item shootItem = transformer.getShootItem(altMode);
							final boolean isCreative = player.capabilities.isCreativeMode;

							if(isCreative || player.inventory.hasItem(shootItem)) {
								TFNetworkManager.networkWrapper.sendToServer(new MessageVehicleShoot(player));

								if(!isCreative) {
									player.inventory.consumeInventoryItem(shootItem);
								}
							}
						}

						if(shotsLeft > transformer.getShots(altMode)) {
							shotsLeft = transformer.getShots(altMode);
						}

						shotsLeft--;

						if(shotsLeft <= 0) {
							shootCooldown = 20;
							reloading = true;
						}
					}
				}
				else if(!reloading) {
					shootCooldown = 20;
					reloading = true;
				}
			}
		}
	}
}
