package week4;

import java.util.Random;

public class ArrayBag<T> implements Bag<T>{
	
	private final static int DEFAULT_CAPACITY = 100;
	private T[] bag;
	private int numberOfEntries;
	
	@SuppressWarnings("unchecked")
	public ArrayBag() {
		this(DEFAULT_CAPACITY);
	}
	
	@SuppressWarnings("unchecked")
	public ArrayBag(int capacity){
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
		
		if (numberOfEntries >= DEFAULT_CAPACITY) {
			return false;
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
		T lastItem = bag[numberOfEntries--];
		bag[numberOfEntries--] = null;
		numberOfEntries--;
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
		return true;
	}

	@Override
	public void clear() {
		while(!isEmpty()) {
			remove();
		}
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
		T[] result = (T[]) new Object[numberOfEntries];
		for(int i=0; i<numberOfEntries; i++) {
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

}
