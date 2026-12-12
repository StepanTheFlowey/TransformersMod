package fiskfille.tf.common.item;

import fiskfille.tf.common.energon.power.EnergyStorage;
import fiskfille.tf.common.energon.power.IEnergyContainerItem;
import fiskfille.tf.helper.TFFormatHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.StatCollector;

import java.util.List;

public class ItemEnergyContainer extends Item implements IEnergyContainerItem {
	protected final float capacity;

	public ItemEnergyContainer(final float max) {
		setMaxStackSize(1);
		capacity = max;
	}

	@Override
	public void addInformation(final ItemStack itemstack, final EntityPlayer player, final List list, final boolean flag) {
		list.add(StatCollector.translateToLocalFormatted("gui.emb.storage", TFFormatHelper.formatNumber(getEnergyStored(itemstack)), TFFormatHelper.formatNumber(getEnergyCapacity(itemstack))));
	}

	@Override
	public float receiveEnergy(final ItemStack itemstack, final float amount, final boolean simulate) {
		if(amount <= EnergyStorage.quant) {
			return 0F;
		}

		NBTTagCompound nbt = itemstack.getTagCompound();
		if(nbt == null) {
			itemstack.setTagCompound(nbt = new NBTTagCompound());
		}

		float energy = nbt.getFloat("Energy");
		final float energyReceived = Math.min(getEnergyCapacity(itemstack) - energy, amount);

		if(!simulate) {
			energy += energyReceived;
			nbt.setFloat("Energy", energy);
		}

		return energyReceived;
	}

	@Override
	public float extractEnergy(final ItemStack itemstack, final float amount, final boolean simulate) {
		final NBTTagCompound nbt = itemstack.getTagCompound();
		if(nbt == null || !nbt.hasKey("Energy")) {
			return 0F;
		}

		float energy = nbt.getFloat("Energy");
		final float energyExtracted = Math.min(energy, amount);

		if(!simulate) {
			energy -= energyExtracted;

			if(energy < EnergyStorage.quant) {
				nbt.removeTag("Energy");
				if(nbt.hasNoTags()) {
					itemstack.setTagCompound(null);
				}
			}
			else {
				nbt.setFloat("Energy", energy);
			}
		}

		return energyExtracted;
	}

	@Override
	public float getEnergyStored(final ItemStack itemstack) {
		if(!itemstack.hasTagCompound() || !itemstack.getTagCompound().hasKey("Energy")) {
			return 0F;
		}

		return itemstack.getTagCompound().getFloat("Energy");
	}

	@Override
	public float getEnergyCapacity(final ItemStack itemstack) {
		return capacity;
	}
}
