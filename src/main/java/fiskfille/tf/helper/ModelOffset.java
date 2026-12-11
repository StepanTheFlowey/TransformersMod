package fiskfille.tf.helper;

/**
 * @author gegy1000
 */
public final class ModelOffset {
	public float headOffsetY = 0;
	public float headOffsetX = 0;
	public float headOffsetZ = 0;

	private final boolean initialized;

	public ModelOffset(final boolean init) {
		initialized = init;
	}

	public boolean isInitialized() {
		return initialized;
	}
}
