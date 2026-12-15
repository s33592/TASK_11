package ex5;
/*
 * Refactoring:
 * - Divergent change: Splitting the logic into 2 classes. Formatting rules moved to CsvFormatter,
 *   CsvWriter now only writes the formatted lines to System.out.
 * - Formatting methods return Strings instead of printing.
 * - Replaced manual quote-escaping loop with String.replace (Substitute Algorithm).
 * - Replaced magic characters with constants.
 *  - Removed the empty constructor
 */
public class CsvWriter {
	private final CsvFormatter formatter = new CsvFormatter();

	public void write(String[][] lines) {
		for (String[] fields : lines) {
			System.out.println(formatter.formatLine(fields));
		}
	}
}