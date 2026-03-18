package week2;

import week2.exceptions.*;

public class WaterTank {
	private double content, capacity;
	
	public WaterTank(double cap) throws TankNotBuiltException{
		// precondition: cap>0
		// postcondition: new tank has capacity and content 0
		if(cap > 0) {
			capacity = cap;
			content = 0;
		}
		else {
			throw new TankNotBuiltException();
		}
	}
	
	public void add(double amt) throws TankAddException {
		// precondition: amt <= capacity - content
		// postcondition: content = (old) content + amt
		if(amt > 0 && amt <= (capacity - content)) {
			content = content + amt;
		}
		else {
			throw new TankAddException();
		}
	}
	
	public void remove(double amt) throws TankRemoveException{
		// precondition: amt >= 0 && amt <= content
		// postcondition: content = (old) content - amt
		if(amt >= 0 && amt <= content) {
			content = content - amt;
		}
		else {
			throw new TankRemoveException();
		}
	}
	
	// Observations
	public boolean isEmpty() {
		return content < 0.001;
	}
	public double getContent() {
		return content;
	}
	public double getCapacity() {
		return capacity;
	}

}


