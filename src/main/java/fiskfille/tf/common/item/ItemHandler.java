package fiskfille.tf.common.item;

import fiskfille.tf.common.data.TFWorldData;
import fiskfille.tf.common.event.ItemHandlerEvent;
import fiskfille.tf.common.event.ItemStitchEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedList;

public final class ItemHandler {
	private static final HashMap<Class, String> itemHandlers = new HashMap<>();
	public static boolean hasInit = false;

	public static void init() {
		final LinkedList<String> names = new LinkedList<>();
		final LinkedList<String> domains = new LinkedList<>();

		MinecraftForge.EVENT_BUS.post(new ItemHandlerEvent.Init(itemHandlers));
		hasInit = true;

		for(final HashMap.Entry<Class, String> e : itemHandlers.entrySet()) {
			for(final Field field : e.getKey().getFields()) {
				final String s = field.getType().getName();

				if(s.equals(ItemStack[].class.getName())) {
					names.add(field.getName());
					domains.add(e.getValue());
				}
			}
		}

		ItemMetaBasic.iconNames = names.toArray(new String[names.size()]);
		ItemMetaBasic.iconDomains = domains.toArray(new String[domains.size()]);
	}

	public static void load(final World world) {
		final TFWorldData data = TFWorldData.get(world);
		MinecraftForge.EVENT_BUS.post(new ItemStitchEvent.Pre(world));

		for(final HashMap.Entry<Class, String> e : itemHandlers.entrySet()) {
			for(final Field field : e.getKey().getFields()) {
				final String s = field.getType().getName();

				if(s.equals(ItemStack[].class.getName())) {
					try {
						final ItemStack[] itemstacks = new ItemStack[65];
						final String name = field.getName();
						int id = data.getNextAvailableId();

						if(data.subItems.containsKey(name)) {
							id = data.subItems.get(name);
						}
						else {
							data.subItems.put(name, id);
						}

						for(int amount = 0; amount < itemstacks.length; ++amount) {
							itemstacks[amount] = new ItemStack(TFItems.craftingMaterial, amount, id);
						}

						field.set(null, itemstacks);
					}
					catch(final Exception exception) {
						exception.printStackTrace();
					}
				}
			}
		}

		ItemMetaBasic.subItems = data.subItems;
		MinecraftForge.EVENT_BUS.post(new ItemStitchEvent.Post(world));
	}

	public static boolean matches(final ItemStack itemstack, final ItemStack[] item) {
		return itemstack != null && item[1].getItem() == itemstack.getItem() && item[1].getItemDamage() == itemstack.getItemDamage();
	}
}
