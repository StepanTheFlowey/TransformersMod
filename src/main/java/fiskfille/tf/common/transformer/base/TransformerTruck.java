package fiskfille.tf.common.transformer.base;

import fiskfille.tf.common.entity.EntityMissile;
import fiskfille.tf.common.item.TFItems;
import fiskfille.tf.common.motion.TFMotionManager;
import fiskfille.tf.config.TFConfig;
import fiskfille.tf.helper.TFHelper;
import fiskfille.tf.helper.TFVectorHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.Vec3;

import java.util.concurrent.ThreadLocalRandom;

/**
 * @author gegy1000
 */
public abstract class TransformerTruck extends Transformer {
	public TransformerTruck(final String name) {
		super(name);
	}

	@Override
	public float fall(final EntityPlayer player, final float distance, final int altMode) {
		return TFHelper.isFullyTransformed(player) ? distance / 4 : super.fall(player, distance, altMode);
	}

	@Override
	public boolean hasStealthForce(final EntityPlayer player, final int altMode) {
		return true;
	}

	@Override
	public boolean canJumpAsVehicle(final EntityPlayer player, final int altMode) {
		return TFHelper.isInStealthMode(player);
	}

	@Override
	public float getHeightOffset(final EntityPlayer player, final int altMode) {
		return -1F;
	}

	@Override
	public boolean canUseNitro(final EntityPlayer player, final int altMode) {
		return !TFHelper.isInStealthMode(player);
	}

	@Override
	public void updateMovement(final EntityPlayer player, final int altMode) {
		TFMotionManager.motion(player, 40, 60, 20, 10, false, true, TFHelper.isInStealthMode(player));
	}

	@Override
	public boolean canShoot(final EntityPlayer player, final int altMode) {
		return TFHelper.isInStealthMode(player);
	}

	@Override
	public Item getShootItem(final int altMode) {
		return TFItems.missile;
	}

	@Override
	public Entity getShootEntity(final EntityPlayer player, final int altMode) {
		final EntityMissile entityMissile = new EntityMissile(player.worldObj, player, TFConfig.allowMissileExplosions, TFHelper.isInStealthMode(player));
		return entityMissile;
	}

	@Override
	public int getShots(final int altMode) {
		return 8;
	}

	@Override
	public void doNitroParticles(final EntityPlayer player, final int altMode) {
		final ThreadLocalRandom rand = ThreadLocalRandom.current();

		for(int i = 0; i < 4; ++i) {
			final Vec3 side = TFVectorHelper.getBackSideCoords(player, 0.15F, i < 2, -0.9, false);
			player.worldObj.spawnParticle("smoke", side.xCoord, side.yCoord, side.zCoord, rand.nextFloat() / 20, rand.nextFloat() / 20, rand.nextFloat() / 20);
		}

		for(int i = 0; i < 10; ++i) {
			final Vec3 side = TFVectorHelper.getBackSideCoords(player, 0.15F, i < 2, -0.9, false);
			player.worldObj.spawnParticle("smoke", side.xCoord, side.yCoord, side.zCoord, rand.nextFloat() / 10, rand.nextFloat() / 10 + 0.05F, rand.nextFloat() / 10);
		}
	}
}
