package fiskfille.tf.common.groundbridge;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.StatCollector;

import java.util.Arrays;

public enum GroundBridgeError {
	INVALID_COORDS, NOT_ENOUGH_SPACE, NOT_ENOUGH_ENERGY, NO_PORTAL_LINKED, PORTAL_OBSTRUCTED, OUT_OF_BOUNDS;

	public static class ErrorContainer {
		private final GroundBridgeError error;
		private final int[] arguments;

		public ErrorContainer(final GroundBridgeError error, final int... arguments) {
			this.error = error;
			this.arguments = arguments;
		}

		public GroundBridgeError getError() {
			return error;
		}

		public String translate() {
			return StatCollector.translateToLocalFormatted("ground_bridge.error." + error.name().toLowerCase(), Arrays.stream(arguments).boxed().toArray());
		}

		public void toBytes(final ByteBuf buf) {
			buf.writeByte(error.ordinal());
			buf.writeByte(arguments.length);

			for(final int argument : arguments) {
				buf.writeInt(argument);
			}
		}

		public static ErrorContainer fromBytes(final ByteBuf buf) {
			try {
				final GroundBridgeError error = GroundBridgeError.values()[buf.readByte()];

				final byte length = buf.readByte();
				final int[] list = new int[length];
				for(byte i = 0; i < length; ++i) {
					list[i] = buf.readInt();
				}

				return new ErrorContainer(error, list);
			}
			catch(final Exception e) {
				e.printStackTrace();
			}

			return null;
		}

		@Override
		public String toString() {
			return getError().toString();
		}

		@Override
		public boolean equals(final Object object) {
			if(object instanceof ErrorContainer) {
				final ErrorContainer container = (ErrorContainer) object;
				if(container.error != error) {
					return false;
				}

				return Arrays.equals(container.arguments, arguments);
			}

			return false;
		}
	}
}
