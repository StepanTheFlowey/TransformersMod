package fiskfille.tf.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

public final class TFParticles {
	private static final Minecraft mc = Minecraft.getMinecraft();

	public static EntityFX spawnParticle(final TFParticleType particleType, final double x, final double y, final double z, final float motionX, final float motionY, final float motionZ) {
		if(mc != null && mc.renderViewEntity != null && mc.effectRenderer != null && mc.theWorld.isRemote) {
			int particleSetting = mc.gameSettings.particleSetting;

			if(particleSetting == 1 && mc.theWorld.rand.nextInt(3) == 0) {
				particleSetting = 2;
			}

			final double diffX = mc.renderViewEntity.posX - x;
			final double diffY = mc.renderViewEntity.posY - y;
			final double diffZ = mc.renderViewEntity.posZ - z;
			final int maxRenderDistance = 16;

			if(diffX * diffX + diffY * diffY + diffZ * diffZ > maxRenderDistance * maxRenderDistance) {
				return null;
			}
			else if(particleSetting > 1) {
				return null;
			}
			else {
				try {
					final EntityFX particle = particleType.particleClass.getConstructor(World.class, double.class, double.class, double.class, double.class, double.class, double.class).newInstance(mc.theWorld, x, y, z, motionX, motionY, motionZ);
					mc.effectRenderer.addEffect(particle);
					return particle;
				}
				catch(final Exception e) {
					e.printStackTrace();
				}

				return null;
			}
		}

		return null;
	}
}
