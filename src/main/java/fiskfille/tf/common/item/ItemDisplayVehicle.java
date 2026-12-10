package fiskfille.tf.common.item;

import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fiskfille.tf.TransformersAPI;
import fiskfille.tf.common.transformer.base.Transformer;

public class ItemDisplayVehicle extends Item {
	public ItemDisplayVehicle() {
		setMaxStackSize(1);
		setHasSubtypes(true);
	}

	@Override
	public String getItemStackDisplayName(final ItemStack stack) {
		final Transformer transformer = TransformersAPI.getTransformers().get(stack.getItemDamage());

		if(transformer != null) {
			return StatCollector.translateToLocal("item.display_" + transformer.getName().toLowerCase().replaceAll(" ", "_") + ".name");
		}
		else {
			return super.getItemStackDisplayName(stack);
		}
	}

	@Override
	public void addInformation(final ItemStack itemstack, final EntityPlayer player, final List info, final boolean p_77624_4_) {
		info.add("Equippable");
	}

	public static void setNBTData(final ItemStack itemstack) {
		int transformerIndex = 0;

		for(final Transformer transformer : TransformersAPI.getTransformers()) {
			if(transformerIndex == itemstack.getItemDamage()) {
				final ItemStack head = new ItemStack(transformer.getHelmet());
				final ItemStack chest = new ItemStack(transformer.getChestplate());
				final ItemStack legs = new ItemStack(transformer.getLeggings());
				final ItemStack feet = new ItemStack(transformer.getBoots());

				final ItemStack[] itemstacks = {head, chest, legs, feet};
				final NBTTagList itemsList = new NBTTagList();

				for(int i = 0; i < itemstacks.length; ++i) {
					if(itemstacks[i] != null) {
						final NBTTagCompound itemTag = new NBTTagCompound();
						itemTag.setByte("Slot", (byte) i);
						itemstacks[i].writeToNBT(itemTag);
						itemsList.appendTag(itemTag);
					}
				}

				itemstack.getTagCompound().setTag("Items", itemsList);
				break;
			}

			transformerIndex++;
		}
	}

	@Override
	public ItemStack onItemRightClick(final ItemStack itemstack, final World world, final EntityPlayer player) {
		if(!itemstack.hasTagCompound()) {
			itemstack.setTagCompound(new NBTTagCompound());
		}

		if(player.isSneaking()) {
			ItemStack[] armorFromNBT = getArmorFromNBT(itemstack);

			if(armorFromNBT == null) {
				setNBTData(itemstack);
				armorFromNBT = getArmorFromNBT(itemstack);
			}

			player.setCurrentItemOrArmor(0, null);

			for(int i = 0; i < 4; ++i) {
				if(player.getCurrentArmor(i) != null) {
					if(!player.inventory.addItemStackToInventory(player.getCurrentArmor(i))) {
						if(!player.worldObj.isRemote) {
							player.entityDropItem(player.getCurrentArmor(i), 0);
						}
					}
				}

				player.setCurrentItemOrArmor(i + 1, armorFromNBT[3 - i]);
			}
		}

		return itemstack;
	}

	public static ItemStack[] getArmorFromNBT(final ItemStack itemstack) {
		if(itemstack.hasTagCompound() && itemstack.getTagCompound().hasKey("Items")) {
			final NBTTagList nbtItems = itemstack.getTagCompound().getTagList("Items", 10);
			final ItemStack[] items = new ItemStack[4];

			for(int i = 0; i < nbtItems.tagCount(); ++i) {
				final NBTTagCompound item = nbtItems.getCompoundTagAt(i);
				final byte slot = item.getByte("Slot");

				if(slot >= 0 && slot < items.length) {
					items[slot] = ItemStack.loadItemStackFromNBT(item);
				}
			}

			return items;
		}

		return null;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerIcons(final IIconRegister par1IconRegister) {
	}

	@Override
	public void getSubItems(final Item item, final CreativeTabs tab, final List subItems) {
		int index = 0;

		for(final Transformer transformer : TransformersAPI.getTransformers()) {
			subItems.add(new ItemStack(this, 1, index));
			index++;
		}
	}
}
