package fiskfille.tf;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class TFLog {
	private static final Logger logger = LogManager.getLogger("Transformers Mod");

	public static void info(final String s, final Object... args) {
		log(Level.INFO, s, args);
	}

	public static void error(final String s, final Object... args) {
		log(Level.ERROR, s, args);
	}

	public static void warn(final String s, final Object... args) {
		log(Level.WARN, s, args);
	}

	private static void log(final Level level, String s, final Object... args) {
		if(args.length > 0) {
			s = String.format(s, args);
		}

		logger.log(level, s);
	}
}
