package fiskfille.tf.common.item;

import java.util.List;

import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import fiskfille.tf.common.entity.EntityBassCharge;
import fiskfille.tf.common.transformer.TransformerSubwoofer;
import fiskfille.tf.helper.TFHelper;

public class ItemBassBlaster extends Item {
	public ItemBassBlaster() {
		setMaxDamage(1500);
		setMaxStackSize(1);
		setFull3D();
	}

	@Override
	public void onPlayerStoppedUsing(final ItemStack stack, final World world, final EntityPlayer player, final int time) {
		if(TFHelper.getTransformer(player) instanceof TransformerSubwoofer && !world.isRemote && (player.inventory.hasItem(TFItems.energonCrystalShard) || player.capabilities.isCreativeMode)) {
			stack.damageItem(1, player);

			if(!player.capabilities.isCreativeMode) {
				player.inventory.consumeInventoryItem(TFItems.energonCrystalShard);
			}
		}
	}

	@Override
	public void onUsingTick(final ItemStack stack, final EntityPlayer player, final int count) {
		final int duration = getMaxItemUseDuration(stack) - count;

		if(duration < 60) {
			if(player.inventory.hasItem(TFItems.energonCrystalShard) || player.capabilities.isCreativeMode) {
				final World world = player.worldObj;

				for(int i = 0; i < 2; ++i) {
					world.playSoundAtEntity(player, "note.bass", 1.0F, 0.8F);
				}

				if(!world.isRemote) {
					final EntityBassCharge entity = new EntityBassCharge(world, player);

					if(TFHelper.isFullyTransformed(player)) {
						entity.posY -= 1.;
					}

					world.spawnEntityInWorld(entity);
				}
			}
		}
	}

	@Override
	public ItemStack onItemRightClick(final ItemStack stack, final World world, final EntityPlayer player) {
		if(TFHelper.getTransformer(player) instanceof TransformerSubwoofer && (player.inventory.hasItem(TFItems.energonCrystalShard) || player.capabilities.isCreativeMode)) {
			player.setItemInUse(stack, getMaxItemUseDuration(stack));
		}

		return stack;
	}

	@Override
	public ItemStack onEaten(final ItemStack stack, final World world, final EntityPlayer player) {
		return stack;
	}

	@Override
	public int getMaxItemUseDuration(final ItemStack stack) {
		return 72000;
	}

	@Override
	public EnumAction getItemUseAction(final ItemStack stack) {
		return EnumAction.none;
	}

	public List<Entity> getEntitiesNear(final World world, final double x, final double y, final double z, final float par4) {
		final List<Entity> list = world.selectEntitiesWithinAABB(EntityLivingBase.class, AxisAlignedBB.getBoundingBox(x - par4, y - par4, z - par4, x + par4, y + par4, z + par4), IEntitySelector.selectAnything);
		return list;
	}
}
