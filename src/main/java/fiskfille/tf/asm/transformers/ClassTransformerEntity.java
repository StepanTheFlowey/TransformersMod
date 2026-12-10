package fiskfille.tf.asm.transformers;

import fiskfille.tf.asm.ASMHooksClient;
import fiskfille.tf.asm.TFTranslator;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.util.List;

public class ClassTransformerEntity extends ClassTransformerBase {
	public static String varPlayer;
	public static String varEntity;

	public ClassTransformerEntity() {
		super("net.minecraft.entity.Entity");
	}

	@Override
	public boolean processMethods(final List<MethodNode> methods) {
		boolean flag = false;

		for(final MethodNode method : methods) {
			if(method.name.equals(TFTranslator.getMappedName("c", "getBrightnessForRender")) && method.desc.equals("(F)I")) {
				final InsnList list = new InsnList();
				int startIndex = -1;
				int endIndex = -1;

				for(int i = 0; i < method.instructions.size(); ++i) {
					final AbstractInsnNode node = method.instructions.get(i);

					if(i + 9 < method.instructions.size()) {
						final AbstractInsnNode endNode = method.instructions.get(i + 9);

						if(endNode instanceof VarInsnNode && ((VarInsnNode) endNode).var == 6 && endNode.getOpcode() == ISTORE) {
							startIndex = i;
							endIndex = i + 9;
							list.add(new VarInsnNode(ALOAD, 0));
							list.add(new MethodInsnNode(INVOKESTATIC, Type.getInternalName(ASMHooksClient.class), "getBrightnessForRender", "(L" + varEntity + ";)I", false));
						}
					}

					if(i >= startIndex && i < endIndex) {
						continue;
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
