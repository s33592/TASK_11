package ex4;

import java.io.*;

/*
 * Refactoring:
 * - Feature envy: printPerson() worked only with Person's fields (first, middle, last).
 *   The "first [middle] last" formatting was moved into Person.fullName() (Move Method).
 * - Duplicated null check on middle: now handled in one place in Person (hasMiddleName()).
 * - The method now writes the result of person.fullName() in a single call.
 * - Replaced the java.io.* wildcard import with specific imports.
 * Method signature and output are unchanged.
 */
public class Client1 {

	public static void printPerson(Writer out, Person person) throws IOException {
		out.write(person.fullName());
	}
}