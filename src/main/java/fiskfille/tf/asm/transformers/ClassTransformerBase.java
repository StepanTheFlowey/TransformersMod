package fiskfille.tf.asm.transformers;

import fiskfille.tf.TFLog;
import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.List;

public abstract class ClassTransformerBase implements IClassTransformer, Opcodes {
	protected final String classPath;
	protected final String unobfClass;

	public ClassTransformerBase(final String classPath) {
		this.classPath = classPath;
		this.unobfClass = classPath.substring(classPath.lastIndexOf('.') + 1);
	}

	@Override
	public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
		try {
			if(transformedName.equals(classPath)) {
				TFLog.info("Patching class %s (%s)", unobfClass, name);

				final ClassReader classReader = new ClassReader(bytes);
				final ClassNode classNode = new ClassNode();
				classReader.accept(classNode, 0);

				setupMappings();
				final boolean success = processFields(classNode.fields) && processMethods(classNode.methods);

				final ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
				classNode.accept(classWriter);

				if(success) {
					TFLog.info("Patching class %s done", unobfClass);
				}
				else {
					TFLog.error("Patching class %s FAILED!", unobfClass);
				}

				return classWriter.toByteArray();
			}
		}
		catch(final Exception e) {
			e.printStackTrace();
		}

		return bytes;
	}

	public abstract boolean processMethods(List<MethodNode> methods);

	public abstract boolean processFields(List<FieldNode> fields);

	public abstract void setupMappings();
}
