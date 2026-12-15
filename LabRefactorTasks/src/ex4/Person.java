package ex4;

public class Person {
	public String last;

	public String first;

	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	/** "first [middle] last" */
	public String fullName() {
		return first + " " + (hasMiddleName() ? middle + " " : "") + last;
	}

	/** "last, first [middle]" */
	public String lastFirstName() {
		return last + ", " + first + (hasMiddleName() ? " " + middle : "");
	}

	/** Checks if the person has a middle name**/
	private boolean hasMiddleName() {
		return middle != null;
	}
}