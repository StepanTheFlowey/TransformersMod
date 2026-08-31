package fiskfille.tf.common.item;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class ItemMetaBasic extends Item {
	public static HashMap<String, Integer> subItems = new HashMap<>();
	public static String[] iconNames;
	public static String[] iconDomains;
	public final HashMap<String, IIcon> mappedIcons = new HashMap<>();

	public ItemMetaBasic() {
		setHasSubtypes(true);
	}

	@Override
	public void getSubItems(final Item item, final CreativeTabs tab, final List list) {
		final ArrayList<Double> list1 = new ArrayList<>();

		for(final HashMap.Entry<String, Integer> e : subItems.entrySet()) {
			list1.add(e.getValue().doubleValue());
		}

		Collections.sort(list1);

		for(final Double aDouble : list1) {
			list.add(new ItemStack(this, 1, aDouble.intValue()));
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
			for(final HashMap.Entry<String, Integer> e : subItems.entrySet()) {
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
