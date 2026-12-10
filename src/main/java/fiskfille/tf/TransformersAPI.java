package fiskfille.tf;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import fiskfille.tf.client.displayable.Displayable;
import fiskfille.tf.common.energon.Energon;
import fiskfille.tf.common.transformer.base.Transformer;
import net.minecraft.item.Item;

import java.util.List;
import java.util.Map;

/**
 * @author gegy1000, FiskFille
 */
public final class TransformersAPI {
	private static final List<Transformer> transformers = Lists.newArrayList();
	private static final List<Energon> energonTypes = Lists.newArrayList();
	private static final Map<Item, Displayable> displayables = Maps.newHashMap();
	private static final List<Item> displayablesServer = Lists.newArrayList();

	/**
	 * Used to register the specified Transformer.
	 *
	 * @param transformer The Transformer registered.
	 */
	public static void registerTransformer(final Transformer transformer) {
		if(!transformers.contains(transformer)) {
			transformers.add(transformer);
		}
		else {
			System.err.println("[TransformersAPI] " + transformer.getName() + " has already been registered!");
		}
	}

	/**
	 * @return a list of registered Transformers.
	 */
	public static List<Transformer> getTransformers() {
		return transformers;
	}

	/**
	 * Gets an instance of a Transformer by name.
	 *
	 * @param name The name of the Transformer
	 * @return the Transformer with the specified name, or null if there is none.
	 */
	public static Transformer getTransformerByName(final String name) {
		for(final Transformer transformer : transformers) {
			if(transformer.getName().equals(name)) {
				return transformer;
			}
		}

		return null;
	}

	/**
	 * Used to register the specified energon type.
	 *
	 * @param energon The energon type being registered.
	 */
	public static void registerEnergonType(final Energon energon) {
		if(!energonTypes.contains(energon)) {
			energonTypes.add(energon);
		}
		else {
			System.err.println("[TransformersAPI] A mod is trying to register an energon type twice!");
		}
	}

	/**
	 * @return a list of registered Energon Types.
	 */
	public static List<Energon> getEnergonTypes() {
		return energonTypes;
	}

	/**
	 * @param name The name of the energon type
	 * @return an instance of an energon type with the specified name
	 */
	public static Energon getEnergonTypeByName(final String name) {
		for(final Energon energon : energonTypes) {
			if(energon.getId().equals(name)) {
				return energon;
			}
		}

		return null;
	}

	/**
	 * Used to register the specified Displayable.
	 *
	 * @param item             The item to be assigned to.
	 * @param displayableClass The Displayable registered.
	 */
	public static void registerDisplayable(final Item item, final Class<? extends Displayable> displayableClass) {
		final Side side = FMLCommonHandler.instance().getSide();

		if(side == Side.CLIENT) {
			try {
				final Displayable displayable = displayableClass.newInstance();
				displayables.put(item, displayable);
			}
			catch(final Exception e) {
				e.printStackTrace();
			}
		}
		else {
			displayablesServer.add(item);
		}
	}

	/**
	 * @return a list of registered Displayables.
	 */
	public static Map<Item, Displayable> getDisplayables() {
		return displayables;
	}

	/**
	 * @param item The item to get the Displayable for.
	 * @return the Displayable for the specific item.
	 */
	public static Displayable getDisplayableFor(final Item item) {
		for(final Map.Entry<Item, Displayable> e : displayables.entrySet()) {
			if(e.getKey() == item) {
				return e.getValue();
			}
		}

		return null;
	}

	/**
	 * @param item The item to query
	 * @return if the specific item has a Displayable on the client side.
	 */
	public static boolean hasDisplayable(final Item item) {
		final Side side = FMLCommonHandler.instance().getSide();

		if(side == Side.CLIENT) {
			return getDisplayableFor(item) != null;
		}
		else {
			return displayablesServer.contains(item);
		}
	}
}
