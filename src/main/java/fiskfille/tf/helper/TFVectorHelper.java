package fiskfille.tf.helper;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

/**
 * @author FiskFille
 */
public final class TFVectorHelper {
	public static Vec3 getBackSideCoords(final EntityPlayer player, final double amount, final boolean side, final double backAmount, final boolean pitch) {
		final Vec3 front = getFrontCoords(player, backAmount, pitch).addVector(-player.posX, -player.boundingBox.minY, -player.posZ);
		return getSideCoords(player, amount, side).addVector(front.xCoord, front.yCoord, front.zCoord);
	}

	public static Vec3 add(final Vec3 vec31, final Vec3 vec32) {
		return vec31.addVector(vec32.xCoord, vec32.yCoord, vec32.zCoord);
	}

	public static Vec3 getSideCoords(final EntityPlayer player, final double amount, final int side) {
		final float rotationPitch = player.rotationPitch;
		final float rotationYaw = player.rotationYaw + side;
		final double posX = player.posX;
		final double posY = player.boundingBox.minY;
		final double posZ = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(posX, posY, posZ);
		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-rotationPitch * 0.017453292F);
		final float f6 = MathHelper.sin(-rotationPitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getSideCoords(final EntityPlayer player, final double amount, final boolean side) {
		final float f1 = 0;
		final float rotationYaw = player.rotationYaw + (side ? -90 : 90);
		final double posX = player.posX;
		final double posY = player.boundingBox.minY;
		final double posZ = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(posX, posY, posZ);
		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-f1 * 0.017453292F);
		final float f6 = MathHelper.sin(-f1 * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getSideCoords(final EntityPlayer player, final double amount, final boolean side, final boolean pitch) {
		float rotationPitch = player.rotationPitch;

		if(!pitch) {
			rotationPitch = 0;
		}

		final float rotationYaw = player.rotationYaw + (side ? -90 : 90);
		final double posX = player.posX;
		final double posY = player.boundingBox.minY;
		final double posZ = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(posX, posY, posZ);
		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-rotationPitch * 0.017453292F);
		final float f6 = MathHelper.sin(-rotationPitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getFrontCoords(final EntityPlayer player, final double amount, final boolean pitch) {
		float rotationPitch = player.rotationPitch;
		final float rotationYaw = player.rotationYaw;
		final double posX = player.posX;
		final double posY = player.boundingBox.minY;
		final double posZ = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(posX, posY, posZ);

		if(!pitch) {
			rotationPitch = 0;
		}

		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-rotationPitch * 0.017453292F);
		final float f6 = MathHelper.sin(-rotationPitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getFrontCoords(final EntityPlayer player, final float angle, final double amount) {
		final float rotationPitch = angle;
		final float rotationYaw = player.rotationYaw;
		final double posX = player.posX;
		final double posY = player.boundingBox.minY;
		final double posZ = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(posX, posY, posZ);
		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-rotationPitch * 0.017453292F);
		final float f6 = MathHelper.sin(-rotationPitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getAboveCoords(final EntityPlayer player, final float angle, final double amount) {
		final float rotationPitch = angle;
		final float rotationYaw = player.prevRotationYaw + (player.rotationYaw - player.prevRotationYaw);
		final double d0 = player.posX;
		final double d1 = player.boundingBox.minY;
		final double d2 = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(d0, d1, d2);
		final float f3 = MathHelper.cos(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-rotationYaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-rotationPitch * 0.017453292F);
		final float f6 = MathHelper.sin(-rotationPitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}

	public static Vec3 getVerticalCoords(final EntityPlayer player, final float angle, final double amount) {
		final float pitch = player.rotationPitch - angle;
		final float yaw = angle;
		final double d0 = player.posX;
		final double d1 = player.boundingBox.minY;
		final double d2 = player.posZ;
		final Vec3 vec3 = Vec3.createVectorHelper(d0, d1, d2);
		final float f3 = MathHelper.cos(-yaw * 0.017453292F - (float) Math.PI);
		final float f4 = MathHelper.sin(-yaw * 0.017453292F - (float) Math.PI);
		final float f5 = -MathHelper.cos(-pitch * 0.017453292F);
		final float f6 = MathHelper.sin(-pitch * 0.017453292F);
		final float f7 = f4 * f5;
		final float f8 = f3 * f5;
		final Vec3 vec31 = vec3.addVector(f7 * amount, f6 * amount, f8 * amount);
		return vec31;
	}
}
