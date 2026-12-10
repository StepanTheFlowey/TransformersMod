package fiskfille.tf.common.entity.ai;

import fiskfille.tf.TransformersMod;
import fiskfille.tf.common.entity.EntityTransformer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import java.util.List;

public class EntityAITransform extends EntityAIBase {
	private final EntityTransformer transformer;
	private final Class<? extends Entity> enemy;
	private final World world;

	private final int distance;

	public EntityAITransform(final EntityTransformer transformer, final Class<? extends EntityLivingBase> enemy, final int distance) {
		this.transformer = transformer;
		this.enemy = enemy;
		world = transformer.worldObj;
		this.distance = distance;
	}

	@Override
	public boolean shouldExecute() {
		return true;
	}

	private boolean hasEnemy() {
		final List entities = world.getEntitiesWithinAABBExcludingEntity(transformer, entityBoundingBox(transformer, distance, distance, distance));

		boolean hasEnemy = false;

		for(final Object object : entities) {
			if(enemy.isAssignableFrom(object.getClass()) && object.getClass() != transformer.getClass()) {
				hasEnemy = true;
				break;
			}
		}

		return hasEnemy;
	}

	private AxisAlignedBB entityBoundingBox(final Entity entity, final double x, final double y, final double z) {
		final double dX = x / 2;
		final double dY = y / 2;
		final double dZ = z / 2;

		final double posX = entity.posX;
		final double posY = entity.posY;
		final double posZ = entity.posZ;

		return AxisAlignedBB.getBoundingBox(posX - dX, posY - dY, posZ - dZ, posX + dX, posY + dY, posZ + dZ);
	}

	/**
	 * Returns whether an in-progress EntityAIBase should continue executing
	 */
	@Override
	public boolean continueExecuting() {
		return transformer.isEntityAlive();
	}

	/**
	 * Execute a one shot task or start executing a continuous task
	 */
	@Override
	public void startExecuting() {
	}

	/**
	 * Resets the task
	 */
	@Override
	public void resetTask() {
	}

	/**
	 * Updates the task
	 */
	@Override
	public void updateTask() {
		final boolean hasEnemy = hasEnemy();

		if(hasEnemy != transformer.isTransformed()) {
			final String end = hasEnemy ? "vehicle" : "robot";
			world.playSoundAtEntity(transformer, TransformersMod.modid + ":transform_" + end, 1.0F, 1.0F);
		}

		transformer.setInVehicleMode(hasEnemy);
	}
}
