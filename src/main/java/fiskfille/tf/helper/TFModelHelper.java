package fiskfille.tf.helper;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fiskfille.tf.client.model.player.ModelBipedPartial;
import net.minecraft.entity.Entity;

import java.util.HashMap;

/**
 * @author gegy1000, FiskFille
 */
@SideOnly(Side.CLIENT)
public final class TFModelHelper {
	public static final ModelBipedPartial modelBipedPartial = new ModelBipedPartial();
	public static final HashMap<Entity, ModelOffset> offsets = new HashMap<>();

	/**
	 * @return the model offsets for the specified entity.
	 */
	public static ModelOffset getOffsets(final Entity entity) {
		return offsets.computeIfAbsent(entity, k -> new ModelOffset(false));
	}
}
