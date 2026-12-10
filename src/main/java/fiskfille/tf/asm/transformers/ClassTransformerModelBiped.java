package fiskfille.tf.asm.transformers;

import fiskfille.tf.asm.TFTranslator;
import fiskfille.tf.helper.TFModelHelper;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.util.List;

public class ClassTransformerModelBiped extends ClassTransformerBase {
	public static String varPlayer;
	public static String varEntity;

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
							list.add(new VarInsnNode(ALOAD, 0));
							list.add(new VarInsnNode(ALOAD, 1));
							list.add(new MethodInsnNode(INVOKESTATIC, Type.getInternalName(TFModelHelper.class), "renderBipedPre", TFTranslator.getMappedName("(Lbhm;Lsa;)V", "(Lnet/minecraft/client/model/ModelBiped;Lnet/minecraft/entity/Entity;)V"), false));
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

	@Override
	public boolean processFields(final List<FieldNode> fields) {
		return true;
	}

	@Override
	public void setupMappings() {
		varPlayer = TFTranslator.getMappedName("yz", "net/minecraft/entity/player/EntityPlayer");
		varEntity = TFTranslator.getMappedName("sa", "net/minecraft/entity/Entity");
	}
}
