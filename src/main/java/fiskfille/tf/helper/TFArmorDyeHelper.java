package fiskfille.tf.helper;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public final class TFArmorDyeHelper {
	public static boolean isDyed(final ItemStack itemstack) {
		return itemstack.hasTagCompound() && itemstack.getTagCompound().hasKey("CustomColor");
	}

	public static void removeColor(final ItemStack itemstack) {
		if(itemstack != null) {
			if(itemstack.hasTagCompound()) {
				itemstack.stackTagCompound.removeTag("CustomColor");
				if(itemstack.stackTagCompound.hasNoTags()) {
					itemstack.stackTagCompound = null;
				}
			}
		}
	}

	public static int getPrimaryColor(final ItemStack itemstack) {
		if(itemstack != null && itemstack.hasTagCompound()) {
			return itemstack.stackTagCompound.getCompoundTag("CustomColor").getInteger("PrimaryColor");
		}

		return 0;
	}

	public static int getSecondaryColor(final ItemStack itemstack) {
		if(itemstack != null && itemstack.hasTagCompound()) {
			return itemstack.stackTagCompound.getCompoundTag("CustomColor").getInteger("SecondaryColor");
		}

		return 0;
	}

	public static void setPrimaryColor(final ItemStack itemstack, final int i) {
		if(itemstack.stackTagCompound == null) {
			itemstack.stackTagCompound = new NBTTagCompound();
		}

		final NBTTagCompound colorNbt = itemstack.stackTagCompound.getCompoundTag("CustomColor");
		colorNbt.setInteger("PrimaryColor", i);
		itemstack.stackTagCompound.setTag("CustomColor", colorNbt);
	}

	public static void setSecondaryColor(final ItemStack itemstack, final int i) {
		if(itemstack.stackTagCompound == null) {
			itemstack.stackTagCompound = new NBTTagCompound();
		}

		final NBTTagCompound colorNbt = itemstack.stackTagCompound.getCompoundTag("CustomColor");
		colorNbt.setInteger("SecondaryColor", i);
		itemstack.stackTagCompound.setTag("CustomColor", colorNbt);
	}

	public static boolean areColorsIdentical(final ItemStack... itemstacks) {
		if(itemstacks.length > 1) {
			final int primary = getPrimaryColor(itemstacks[0]);
			final int secondary = getSecondaryColor(itemstacks[0]);

			for(final ItemStack itemstack : itemstacks) {
				if(itemstack == null || getPrimaryColor(itemstack) != primary || getSecondaryColor(itemstack) != secondary) {
					return false;
				}
			}
		}

		return true;
	}
}
