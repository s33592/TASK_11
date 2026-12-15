package ex1;

public class Matcher {
	/*
	* Refactoring:
	* - Separation of concerns the match function was already doing more
	*   things than just comparing the elements against a delta
	*   (preprocessing elements by clipping them to a given upper bound)
	* - The old function was also modifying the actual array which could potentially
	*   cause problems in other functions that use it. That's why by having the clip function we
	*   return the number we need without modifying the original input
	* - Removed dead code (public Matcher()) since it wasn't doing anything to the object
	*   and the Java compiler generates automatically a default constructor when we haven't specified
	*   any
	* */
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta){
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < actual.length; i++){
			int clipped = clip(actual[i],clipLimit);

			if (!isWithinTolerance(expected[i],clipped,delta))
				return false;
		}
		return true;
	}

	private int clip(int value, int clipLimit){
		return Math.min(value,clipLimit);
	}

	private boolean isWithinTolerance(int expected,int actual,int delta){
		return Math.abs(expected - actual) <= delta;
	}
}