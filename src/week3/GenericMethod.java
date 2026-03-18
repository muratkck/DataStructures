package week3;

public class GenericMethod {
	
	// The method is generic but class is not!
	public static <T> T getMidPoint(T[] arr) {
		return arr[arr.length/2];
	}
	
	public static <T> T getFirst(T[] arr) {
		return arr[0];
	}

}
