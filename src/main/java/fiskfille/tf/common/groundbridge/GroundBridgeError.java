package fiskfille.tf.common.groundbridge;

import io.netty.buffer.ByteBuf;

import java.util.List;

import net.minecraft.util.StatCollector;

import com.google.common.collect.Lists;

public enum GroundBridgeError {
	INVALID_COORDS, NOT_ENOUGH_SPACE, NOT_ENOUGH_ENERGY, NO_PORTAL_LINKED, PORTAL_OBSTRUCTED, OUT_OF_BOUNDS;

	public static class ErrorContainer {
		private final GroundBridgeError error;
		private final Integer[] arguments;

		public ErrorContainer(final GroundBridgeError error, final Integer... arguments) {
			this.error = error;
			this.arguments = arguments;
		}

		public GroundBridgeError getError() {
			return error;
		}

		public Integer[] getArguments() {
			return arguments;
		}

		public String translate() {
			return StatCollector.translateToLocalFormatted("ground_bridge.error." + error.name().toLowerCase(), (Object[]) arguments);
		}

		public void toBytes(final ByteBuf buf) {
			buf.writeByte(error.ordinal() & 0xFF);
			buf.writeByte(arguments.length & 0xFF);

			for(int i = 0; i < arguments.length; ++i) {
				buf.writeInt(arguments[i]);
			}
		}

		public static ErrorContainer fromBytes(final ByteBuf buf) {
			try {
				final GroundBridgeError error = GroundBridgeError.values()[buf.readByte()];
				final List<Integer> list = Lists.newArrayList();

				final int length = buf.readByte() & 0xFF;

				for(int i = 0; i < length; ++i) {
					list.add(buf.readInt());
				}

				return new ErrorContainer(error, list.toArray(new Integer[list.size()]));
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
		public boolean equals(final Object obj) {
			if(obj instanceof ErrorContainer) {
				final ErrorContainer container = (ErrorContainer) obj;
				final boolean flag = container.arguments.length == arguments.length;

				if(flag) {
					for(int i = 0; i < arguments.length; ++i) {
						if(!container.arguments[i].equals(arguments[i])) {
							return false;
						}
					}
				}

				return container.error == error && flag;
			}

			return false;
		}
	}
}
