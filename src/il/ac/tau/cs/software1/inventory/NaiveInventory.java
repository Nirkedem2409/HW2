package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] arr;
	private int counter;
	


	public NaiveInventory() {
		this.arr = new Collectible[INITIAL_CAPACITY];
		this.counter = 0;
		
	}

	@Override
	public void collect(Collectible collectible) {
		if (counter == arr.length) {
			Collectible[] newarr = new Collectible[2*arr.length];
			for (int i = 0; i < arr.length ; i++) {
				newarr[i] = arr[i];
			}
			arr = newarr;
		}
		arr[counter] = collectible;
		counter++;
	}

	@Override
	public float getTotalWeight() {
		float sum  = 0.f;
		for (int i =0; i<counter; i++) {
			sum += arr[i].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		return counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return arr;
	}
}
