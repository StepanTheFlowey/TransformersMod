package fiskfille.tf.asm.transformers;

import fiskfille.tf.asm.ASMHooksClient;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public class ClassTransformerGuiContainer extends ClassTransformerMethodProcess {
	public ClassTransformerGuiContainer() {
		super("net.minecraft.client.gui.inventory.GuiContainer", "a", "func_146977_a", "(Laay;)V", "(Lnet/minecraft/inventory/Slot;)V");
	}

	@Override
	public void processMethod(final MethodNode method) {
		final InsnList list = new InsnList();

		for(int i = 0; i < method.instructions.size(); ++i) {
			final AbstractInsnNode node = method.instructions.get(i);

			if(node.getOpcode() == RETURN) {
				list.add(new MethodInsnNode(INVOKESTATIC, Type.getInternalName(ASMHooksClient.class), "renderSlotPost", "()V", false));
			}

			list.add(node);
		}

		method.instructions = list;
	}
}
