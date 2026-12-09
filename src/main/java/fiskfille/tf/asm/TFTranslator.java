package fiskfille.tf.asm;

public final class TFTranslator {
	public static boolean obfuscatedEnv;

	public static String getMappedClassName(String className) {
		return "net/minecraft/" + className.replace(".", "/");
	}

	public static String getMappedName(String name, String devName) {
		return obfuscatedEnv ? name : devName;
	}
}
