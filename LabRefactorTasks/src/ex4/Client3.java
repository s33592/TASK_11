package ex4;

import java.io.*;

/*
 * Refactoring:
 * - Duplicated code: the same "last, first [middle]" formatting as Client2 and Client4,
 *   now in Person.lastFirstName() (Extract Method + Move Method).
 * - Feature envy: display() built the name from Person's fields instead of asking Person.
 * - Removed the repeated out.write() calls and the middle != null check; the method now
 *   writes person.lastFirstName() in one call.
 * - Replaced the java.io.* wildcard import with specific imports.
 * Method signature and output are unchanged.
 */
public class Client3 {

	public static void display(Writer out, Person person) throws IOException {
		out.write(person.lastFirstName());
	}
}
