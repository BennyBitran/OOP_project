/**
 * Thread-free integer counter shared across game listeners and HUD indicators.
 */
public class Counter {
    private int count;

    /**
     * Create a counter initialized to zero.
     */
    public Counter() {
        this(0);
    }

    /**
     * Create a counter with an initial value.
     *
     * @param initial initial count value
     */
    public Counter(int initial) {
        this.count = initial;
    }

    /**
     * Add {@code number} to the current count.
     *
     * @param number delta to add
     */
    public void increase(int number) {
        this.count += number;
    }

    /**
     * Subtract {@code number} from the current count.
     *
     * @param number delta to subtract
     */
    public void decrease(int number) {
        this.count -= number;
    }

    /**
     * @return current counter value
     */
    public int getValue() {
        return this.count;
    }
}
