package fiskfille.tf.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.world.World;

import java.lang.reflect.Constructor;

public final class TFParticles {
	private static final Minecraft mc = Minecraft.getMinecraft();
	private static final World theWorld = mc.theWorld;

	public static EntityFX spawnParticle(final TFParticleType particleType, final double x, final double y, final double z, final float motionX, final float motionY, final float motionZ) {
		if(mc != null && mc.renderViewEntity != null && mc.effectRenderer != null) {
			if(theWorld.isRemote) {
				int particleSetting = mc.gameSettings.particleSetting;

				if(particleSetting == 1 && theWorld.rand.nextInt(3) == 0) {
					particleSetting = 2;
				}

				final double diffX = mc.renderViewEntity.posX - x;
				final double diffY = mc.renderViewEntity.posY - y;
				final double diffZ = mc.renderViewEntity.posZ - z;

				EntityFX particle = null;
				final double maxRenderDistance = 16.0D;

				if(diffX * diffX + diffY * diffY + diffZ * diffZ > maxRenderDistance * maxRenderDistance) {
					return null;
				}
				else if(particleSetting > 1) {
					return null;
				}
				else {
					try {
						final Constructor c = particleType.particleClass.getConstructor(World.class, double.class, double.class, double.class, double.class, double.class, double.class);
						particle = (EntityFX) c.newInstance(theWorld, x, y, z, motionX, motionY, motionZ);

						mc.effectRenderer.addEffect(particle);

						return particle;
					}
					catch(final Exception e) {
						e.printStackTrace();
					}

					return null;
				}
			}
		}

		return null;
	}
}
