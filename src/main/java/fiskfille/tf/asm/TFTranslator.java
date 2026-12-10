package fiskfille.tf.asm;

public final class TFTranslator {
	public static boolean obfuscatedEnv;

	public static String getMappedName(final String name, final String devName) {
		return obfuscatedEnv ? name : devName;
	}
}
