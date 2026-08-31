package fiskfille.tf.asm.transformers;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fiskfille.tf.asm.TFTranslator;
import fiskfille.tf.helper.TFModelHelper;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.util.List;

@SideOnly(Side.CLIENT)
public final class ClassTransformerModelBiped extends ClassTransformerBase {
	public ClassTransformerModelBiped() {
		super("net.minecraft.client.model.ModelBiped");
	}

	@Override
	public boolean processMethods(final List<MethodNode> methods) {
		boolean flag = false;

		for(final MethodNode method : methods) {
			if(method.name.equals(TFTranslator.getMappedName("a", "render")) && method.desc.equals(TFTranslator.getMappedName("(Lsa;FFFFFF)V", "(Lnet/minecraft/entity/Entity;FFFFFF)V"))) {
				final InsnList list = new InsnList();

				for(int i = 0; i < method.instructions.size(); ++i) {
					final AbstractInsnNode node = method.instructions.get(i);

					if(node instanceof MethodInsnNode) {
						final MethodInsnNode methodNode = (MethodInsnNode) node;

						if(methodNode.name.equals(TFTranslator.getMappedName("a", "setRotationAngles")) && methodNode.desc.equals(TFTranslator.getMappedName("(FFFFFFLsa;)V", "(FFFFFFLnet/minecraft/entity/Entity;)V"))) {
							list.add(node);
							list.add(new VarInsnNode(Opcodes.ALOAD, 0));
							list.add(new VarInsnNode(Opcodes.ALOAD, 1));
							list.add(new MethodInsnNode(Opcodes.INVOKESTATIC, Type.getInternalName(TFModelHelper.class), "renderBipedPre", TFTranslator.getMappedName("(Lbhm;Lsa;)V", "(Lnet/minecraft/client/model/ModelBiped;Lnet/minecraft/entity/Entity;)V"), false));
							continue;
						}
					}

					list.add(node);
				}

				method.instructions = list;
				flag = true;
			}
		}

		return flag;
	}
}
