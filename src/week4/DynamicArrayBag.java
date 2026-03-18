package week4;

public class DynamicArrayBag<T> implements Bag<T>{
	
	private final static int DEFAULT_CAPACITY = 25;
	private T[] bag;
	private int numberOfEntries;
	
	public DynamicArrayBag() {
		this(DEFAULT_CAPACITY);
	}
	
	@SuppressWarnings("unchecked")
	public DynamicArrayBag(int capacity){
		bag = (T[]) new Object[capacity];
	}

	@Override
	public int getCurrentSize() {
		return numberOfEntries;
	}

	@Override
	public boolean isEmpty() {
		return numberOfEntries <= 0;
	}

	@Override
	public boolean add(T newEntry) {
		
		if (numberOfEntries >= bag.length) {
			bag = resize(bag.length*2);
		}
		
		bag[numberOfEntries] = newEntry;
		numberOfEntries++;
		return true;
	}

	@Override
	public T remove() {
		if (isEmpty()) {
			return null;
		}
		// For now, remove the last added element
		T lastItem = bag[numberOfEntries-1];
		bag[numberOfEntries-1] = null;
		numberOfEntries--;
		
		if (bag.length >= DEFAULT_CAPACITY && numberOfEntries <= bag.length/4) {
			bag = resize(bag.length/2);
		}
		return lastItem;
	}

	@Override
	public boolean remove(T anEntry) {
		
		int index = getIndexOf(anEntry);
		if (index < 0) {
			return false;
		}
		
		// Replace the found entry with the last one
		bag[index] = bag[numberOfEntries-1];
		bag[numberOfEntries-1] = null;
		numberOfEntries--;
		
		if (bag.length >= DEFAULT_CAPACITY && numberOfEntries <= bag.length/4) {
			bag = resize(bag.length/2);
		}
		return true;
	}

	@Override
	public void clear() {
	    for (int i = 0; i < numberOfEntries; i++) {
	    	bag[i] = null;
	    }
	    numberOfEntries = 0;
	}

	@Override
	public int getFrequencyOf(T anEntry) {
		
		int frequency = 0;
		
		for (int i=0; i<numberOfEntries; i++) {
			if(bag[i].equals(anEntry)) {
				frequency++;
			}
		}

		return frequency;
	}

	@Override
	public boolean contains(T anEntry) {
		return getIndexOf(anEntry) >= 0;
	}

	@SuppressWarnings("unchecked")
	@Override
	public T[] toArray() {
	    if (isEmpty()) return (T[]) new Object[0];
	    
	    T[] result = (T[]) java.lang.reflect.Array.newInstance(
	                            bag[0].getClass(), numberOfEntries);
	    for (int i = 0; i < numberOfEntries; i++) {
	        result[i] = bag[i];
	    }
	    return result;
	}
	
	private int getIndexOf(T anEntry) {
		for(int i=0; i<numberOfEntries; i++) {
			if (bag[i].equals(anEntry)) {
				return i;
			}
		}
		return -1; // Not found
	}
	
	@SuppressWarnings("unchecked")
	private T[] resize(int newCapacity) {
		T[] extendedArray = (T[]) new Object[newCapacity];
		// Copy the elements
		for (int i=0; i<numberOfEntries; i++) {
			extendedArray[i] = bag[i];
		}
		
		return extendedArray;
	}

}
