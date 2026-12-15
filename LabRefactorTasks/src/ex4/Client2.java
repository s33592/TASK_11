package ex4;

/*
 * Refactoring:
 * - Duplicated code: the "last, first [middle]" format was also written in Client3 and
 *   Client4. It now lives in Person.lastFirstName() (Extract Method + Move Method).
 * - Feature envy: formatPerson() only used Person's data, so the logic moved to Person.
 * - Removed the braceless if and the String concatenation with +=.
 * - formatPerson() now just delegates to person.lastFirstName().
 * Method signature and output are unchanged.
 */
public class Client2 {

	public static String formatPerson(Person person) {
		return person.lastFirstName();
	}
}
