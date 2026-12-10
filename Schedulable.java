// INTERFACE = a promise. Any class that says "implements Schedulable"
// promises to have a book method and a cancel method.
public interface Schedulable {
    boolean book(int slot);   // true if the slot was open and is now Taken
    void cancel();            // frees the most recently booked slot
}
