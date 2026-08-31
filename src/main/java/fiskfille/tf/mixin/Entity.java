package fiskfille.tf.mixin;

import fiskfille.tf.helper.TFHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(
	value = net.minecraft.entity.player.EntityPlayer.class
)
public abstract class Entity extends EntityLivingBase {
	public Entity(World p_i1594_1_) {
		super(p_i1594_1_);
	}

	@Override
	public int getBrightnessForRender(float p_70070_1_) {
		final int x = MathHelper.floor_double(posX);
		final int z = MathHelper.floor_double(posZ);

		if(this.worldObj.blockExists(x, 0, z)) {
			final double scale = TFHelper.getHeight(this) / 1.8D;
			final int y = MathHelper.floor_double(boundingBox.minY + scale * 1.62D);
			return this.worldObj.getLightBrightnessForSkyBlocks(x, y, z, 0);
		}

		return 0;
	}
}
