package ex2;

/*
 * Refactoring:
 * - Speculative generality: removed the three unused constructors
 *   (no-arg, message+cause, cause) that no code calls (dead code).
 * - Parameter names arg0 replaced by a meaningful name (message).
 */
public class ConfigurationException extends Exception {

	private static final long serialVersionUID = 1L;

	public ConfigurationException(String message) {
		super(message);
	}
}
