package week3;

public class Pair<T> {
	
	private T first;
	private T second;
	
	public Pair() {
		first = null;
		second = null;
	}
	
	public Pair(T first, T second) {
		this.first = first;
		this.second = second;
	}
	
	public boolean equals(Object other) {
		if (other == null) return false;
		if (getClass() != other.getClass()) return false;
		Pair<T> o = (Pair<T>) other;
		return first.equals(o.first) && second.equals(o.second);
	}

}
