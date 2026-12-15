package ex2;

import java.util.*;

/*
 * Refactoring:
 * - Duplicated code: The duplicated code regarding the reading a property and
 *   then checking if it satisfies certain conditions was moved into the functions
 *   (readPositiveInt, readPositiveMultipleOfInterval).
 * - Long method: load() was split so it now only lists the three settings.
 * - Reused temporary variables (valueString, value) were moved into the helper
 *   methods, so each is declared and used in one place.
 *
 */
public class Configuration {
	public int interval;
	public int duration;
	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = readPositiveInt(props, "interval", "monitor interval", "monitor interval");
		duration = readPositiveMultipleOfInterval(props, "duration", "duration", "duration");
		departure = readPositiveMultipleOfInterval(props, "departure", "departure offset", "departure");
	}

	private int readPositiveMultipleOfInterval(Properties props, String key,
											   String missingMessage, String name)
			throws ConfigurationException {
		int value = readPositiveInt(props, key, missingMessage, name);
		if (value % interval != 0) {
			throw new ConfigurationException(name + " % interval");
		}
		return value;
	}

	private int readPositiveInt(Properties props, String key,
								String missingMessage, String name)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null) {
			throw new ConfigurationException(missingMessage);
		}
		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(name + " > 0");
		}
		return value;
	}
}
