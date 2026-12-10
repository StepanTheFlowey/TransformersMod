package fiskfille.tf.common.item;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.StatCollector;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class ItemMetaBasic extends Item {
	public static Map<String, Integer> subItems = Maps.newHashMap();
	public final Map<String, IIcon> mappedIcons = Maps.newHashMap();

	public static String[] iconNames;
	public static String[] iconDomains;

	public ItemMetaBasic() {
		setHasSubtypes(true);
	}

	@Override
	public void getSubItems(final Item item, final CreativeTabs tab, final List list) {
		final List<Double> list1 = Lists.newArrayList();

		for(final Map.Entry<String, Integer> e : subItems.entrySet()) {
			list1.add(e.getValue().doubleValue());
		}

		Collections.sort(list1);

		for(int i = 0; i < list1.size(); ++i) {
			list.add(new ItemStack(this, 1, list1.get(i).intValue()));
		}
	}

	@Override
	public void onUpdate(final ItemStack itemstack, final World world, final Entity entity, final int slot, final boolean isHeld) {
		if(StringUtils.isNullOrEmpty(getNameFromId(itemstack.getItemDamage()))) {
			if(entity instanceof EntityPlayer) {
				final EntityPlayer player = (EntityPlayer) entity;
				player.inventory.mainInventory[slot] = null;
			}
		}
	}

	@Override
	public String getItemStackDisplayName(final ItemStack stack) {
		return StatCollector.translateToLocal(String.format("item.%s.name", getNameFromId(stack.getItemDamage())));
	}

	@Override
	@SideOnly(Side.CLIENT)
	public IIcon getIconFromDamage(final int damage) {
		return mappedIcons.get(getNameFromId(damage));
	}

	public String getNameFromId(final int id) {
		if(subItems.containsValue(id)) {
			for(final Map.Entry<String, Integer> e : subItems.entrySet()) {
				if(e.getValue() == id) {
					return e.getKey();
				}
			}
		}

		return null;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void registerIcons(final IIconRegister iconRegister) {
		mappedIcons.clear();

		for(int i = 0; i < iconNames.length; ++i) {
			mappedIcons.put(iconNames[i], iconRegister.registerIcon(iconDomains[i] + ":" + iconNames[i]));
		}
	}
}
