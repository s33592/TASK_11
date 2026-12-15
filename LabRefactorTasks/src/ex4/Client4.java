package ex4;

/*
 * Refactoring summary:
 * - Duplicated code: this was the third copy of the "last, first [middle]" format.
 *   It now delegates to Person.lastFirstName() (Extract Method + Move Method).
 * - Alternative classes with different interfaces: Client4.toString() and
 *   Client2.formatPerson() did the same thing under different names. Both now call the
 *   same Person method, so the behavior can't drift apart.
 * - Removed the ternary null check on middle (handled by Person.hasMiddleName()).
 * Method signature and output are unchanged.
 */
public class Client4 {

	public static String toString(Person person) {
		return person.lastFirstName();
	}
}
