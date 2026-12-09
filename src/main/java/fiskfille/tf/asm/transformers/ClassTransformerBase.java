package fiskfille.tf.asm.transformers;

import fiskfille.tf.TFLog;
import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

public abstract class ClassTransformerBase implements IClassTransformer, Opcodes {
	protected final String classPath;
	protected final String unobfClass;

	public ClassTransformerBase(String classPath) {
		this.classPath = classPath;
		this.unobfClass = classPath.substring(classPath.lastIndexOf('.') + 1);
	}

	@Override
	public byte[] transform(String name, String transformedName, byte[] bytes) {
		try {
			if(transformedName.equals(classPath)) {
				TFLog.info("Patching Class %s (%s)", unobfClass, name);

				ClassReader cr = new ClassReader(bytes);
				ClassNode cn = new ClassNode();
				cr.accept(cn, 0);

				setupMappings();
				boolean success = processFields(cn.fields) && processMethods(cn.methods);

				ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
				cn.accept(cw);

				if(success) {
					TFLog.info("Patching Class %s done", unobfClass);
				}
				else {
					TFLog.error("Patching Class %s FAILED!", unobfClass);
				}

				writeClassFile(cw, unobfClass + " (" + name + ")");
				return cw.toByteArray();
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}

		return bytes;
	}

	public abstract boolean processMethods(List<MethodNode> methods);

	public abstract boolean processFields(List<FieldNode> fields);

	public abstract void setupMappings();

	public static void writeClassFile(ClassWriter cw, String name) {
		try {
			File outDir = new File("debug/");
			outDir.mkdirs();
			DataOutputStream dout = new DataOutputStream(new FileOutputStream(new File(outDir, name + ".class")));
			dout.write(cw.toByteArray());
			dout.flush();
			dout.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
