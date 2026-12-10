package fiskfille.tf.helper;

import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import com.google.common.collect.Lists;

public final class TFOreDictHelper {
	public static List<String> getAliases(final ItemStack itemstack) {
		final List<String> list = Lists.newArrayList();
		final int[] ids = OreDictionary.getOreIDs(itemstack);

		for(int i = 0; i < ids.length; ++i) {
			final int id = ids[i];
			list.add(OreDictionary.getOreName(id));
		}

		return list;
	}
}
