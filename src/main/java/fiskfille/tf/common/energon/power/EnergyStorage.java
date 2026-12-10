package fiskfille.tf.common.energon.power;

import static net.minecraft.util.EnumChatFormatting.GRAY;
import static net.minecraft.util.EnumChatFormatting.GREEN;
import static net.minecraft.util.EnumChatFormatting.RED;

import fiskfille.tf.helper.TFFormatHelper;
import io.netty.buffer.ByteBuf;

import java.util.List;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

import com.google.common.collect.Lists;

public class EnergyStorage {
	protected final float maxEnergy;
	protected float energy;
	protected float energyUsage;
	protected float lastEnergy;

	public EnergyStorage(final float max) {
		maxEnergy = max;
	}

	public EnergyStorage copy() {
		final EnergyStorage storage = new EnergyStorage(getMaxEnergy());
		storage.energy = energy;
		storage.energyUsage = energyUsage;
		storage.lastEnergy = lastEnergy;

		return storage;
	}

	public void toBytes(final ByteBuf buf) {
		buf.writeFloat(energy);
		buf.writeFloat(energyUsage);
	}

	public void fromBytes(final ByteBuf buf) {
		energy = buf.readFloat();
		energyUsage = buf.readFloat();
		lastEnergy = energy - energyUsage;
	}

	public void readFromNBT(final NBTTagCompound nbt) {
		final NBTTagCompound storage = nbt.getCompoundTag("EmB");
		energy = storage.getFloat("Energy");
		energyUsage = storage.getFloat("Usage");
		lastEnergy = energy - energyUsage;
	}

	public void writeToNBT(final NBTTagCompound nbt) {
		final NBTTagCompound storage = nbt.getCompoundTag("EmB");
		storage.setFloat("Energy", energy);
		storage.setFloat("Usage", energyUsage);
		nbt.setTag("EmB", storage);
	}

	public float remove(final float amount, final boolean simulate) {
		final float actual = Math.min(amount, getEnergy());

		if(!simulate) {
			energy -= actual;
		}

		return actual;
	}

	public float add(final float amount, final boolean simulate) {
		final float actual = Math.max(Math.min(amount, getMaxEnergy() - getEnergy()), 0);

		if(!simulate) {
			energy += actual;
		}

		return actual;
	}

	public float getEnergy() {
		if(energy <= 1E-16) {
			energy = 0;
		}

		return energy;
	}

	public float getMaxEnergy() {
		return maxEnergy;
	}

	public float set(final float amount) {
		energy = Math.min(getMaxEnergy(), Math.max(0.0F, amount));
		return energy;
	}

	public void setUsage(final float usage) {
		energyUsage = usage;
		lastEnergy = energy;
	}

	public float getUsage() {
		return energyUsage;
	}

	public float calculateUsage() {
		energyUsage = energy - lastEnergy;
		lastEnergy = energy;
		return energyUsage;
	}

	public List<IChatComponent> format() {
		final List<IChatComponent> list = Lists.newArrayList();
		final float usage = getUsage();

		final IChatComponent gain = new ChatComponentText("+").setChatStyle(new ChatStyle().setColor(GREEN));
		final IChatComponent loss = new ChatComponentText("-").setChatStyle(new ChatStyle().setColor(RED));
		final IChatComponent rate = new ChatComponentText(TFFormatHelper.formatNumberPrecise(Math.abs(usage)) + "");
		IChatComponent prefix = new ChatComponentText("").setChatStyle(new ChatStyle().setColor(GRAY));
		prefix = usage > 0 ? gain : usage < 0 ? loss : prefix;

		list.add(new ChatComponentTranslation("gui.emb.storage", TFFormatHelper.formatNumber(getEnergy()), TFFormatHelper.formatNumber(getMaxEnergy())));
		list.add(new ChatComponentTranslation("gui.emb.rate", prefix.appendSibling(rate)).setChatStyle(new ChatStyle().setColor(GRAY)));

		return list;
	}
}
