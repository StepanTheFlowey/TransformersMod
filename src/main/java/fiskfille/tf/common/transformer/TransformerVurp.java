package fiskfille.tf.common.transformer;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import fiskfille.tf.client.keybinds.TFKeyBinds;
import fiskfille.tf.common.achievement.TFAchievements;
import fiskfille.tf.common.block.TFBlocks;
import fiskfille.tf.common.data.TFDataManager;
import fiskfille.tf.common.entity.EntityLaser;
import fiskfille.tf.common.item.ItemVurpsSniper;
import fiskfille.tf.common.item.TFItems;
import fiskfille.tf.common.transformer.base.TransformerCar;
import fiskfille.tf.helper.TFHelper;

/**
 * @author gegy1000, FiskFille
 */
public class TransformerVurp extends TransformerCar {
	public TransformerVurp() {
		super("Vurp");
	}

	@Override
	public Item getHelmet() {
		return TFItems.vurpHelmet;
	}

	@Override
	public Item getChestplate() {
		return TFItems.vurpChestplate;
	}

	@Override
	public Item getLeggings() {
		return TFItems.vurpLeggings;
	}

	@Override
	public Item getBoots() {
		return TFItems.vurpBoots;
	}

	@Override
	public float getHeightOffset(final EntityPlayer player, final int altMode) {
		return -0.3F;
	}

	@Override
	public float getVehicleHeightOffset(final EntityPlayer player, final int altMode) {
		return -1.4F;
	}

	@Override
	public Item getShootItem(final int altMode) {
		return Item.getItemFromBlock(TFBlocks.energonCube);
	}

	@Override
	public Entity getShootEntity(final EntityPlayer player, final int altMode) {
		final EntityLaser entityLaser = new EntityLaser(player.worldObj, player);
		return entityLaser;
	}

	@Override
	public String getShootSound(final int altMode) {
		return "random.fizz";
	}

	@Override
	public float getShootVolume(final int altMode) {
		return 0.3F;
	}

	@Override
	public int getShots(final int altMode) {
		return 64;
	}

	@Override
	public boolean hasRapidFire(final int altMode) {
		return true;
	}

	@Override
	public void tick(final EntityPlayer player, final float timer) {
		super.tick(player, timer);

		final ItemStack heldItem = player.getHeldItem();

		final boolean holdingSniper = heldItem != null && heldItem.getItem() instanceof ItemVurpsSniper;

		final int zoomTimer = TFDataManager.getZoomTimer(player);

		final PotionEffect activePotionEffect = player.getActivePotionEffect(Potion.nightVision);

		if(activePotionEffect == null || activePotionEffect != null && activePotionEffect.getDuration() == 0) {
			if(holdingSniper && zoomTimer > 7) {
				player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1, 0));
			}
			else {
				player.removePotionEffect(Potion.nightVision.id);
			}
		}

		if(player.worldObj.isRemote) {
			if(holdingSniper && TFKeyBinds.keyBindingZoom.getIsKeyPressed() && !TFHelper.isFullyTransformed(player)) {
				if(zoomTimer < 10) {
					TFDataManager.setZoomTimer(player, zoomTimer + 1);
				}
			}
			else {
				if(zoomTimer > 0) {
					TFDataManager.setZoomTimer(player, zoomTimer - 1);
				}
			}
		}

		player.addStat(TFAchievements.vurp, 1);
	}
}
