package fiskfille.tf.asm.transformers;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fiskfille.tf.asm.Hooks;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

@SideOnly(Side.CLIENT)
public final class ClassTransformerGuiContainer extends ClassTransformerMethodProcess {
	public ClassTransformerGuiContainer() {
		super("net.minecraft.client.gui.inventory.GuiContainer", "a", "func_146977_a", "(Laay;)V", "(Lnet/minecraft/inventory/Slot;)V");
	}

	@Override
	public void processMethod(final MethodNode method) {
		final InsnList list = new InsnList();

		for(int i = 0; i < method.instructions.size(); ++i) {
			final AbstractInsnNode node = method.instructions.get(i);

			if(node.getOpcode() == Opcodes.RETURN) {
				list.add(new MethodInsnNode(Opcodes.INVOKESTATIC, Type.getInternalName(Hooks.class), "renderSlotPost", "()V", false));
			}

			list.add(node);
		}

		method.instructions = list;
	}
}
