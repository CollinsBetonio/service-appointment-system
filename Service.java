// ABSTRACT CLASS = a half-finished parent class.
// You cannot do "new Service(...)". You can only make BasicService or PremiumService.
// "implements Schedulable" = Service keeps the promise to have book() and cancel().
public abstract class Service implements Schedulable {

    // The 4 time slots every service has
    public static final String[] SLOT_TIMES = {"9:00 AM", "10:00 AM", "1:00 PM", "2:00 PM"};

    // PRIVATE = nobody outside this class can touch these directly (encapsulation)
    private String code;
    private String name;
    private double baseFee;
    private int duration;          // minutes
    private boolean[] taken;       // taken[0] is true when slot 0 is Taken
    private String[] customers;    // customers[0] is who booked slot 0
    private int lastSlot;          // the most recently booked slot (-1 = none)

    // CONSTRUCTOR = runs when you do "new". It fills in the values.
    public Service(String code, String name, double baseFee, int duration) {
        this.code = code;
        this.name = name;
        this.baseFee = baseFee;
        this.duration = duration;
        this.taken = new boolean[SLOT_TIMES.length];       // all start as false = Open
        this.customers = new String[SLOT_TIMES.length];
        this.lastSlot = -1;
    }

    // GETTERS = the allowed way to read the private values
    public String getCode()     { return code; }
    public String getName()     { return name; }
    public double getBaseFee()  { return baseFee; }
    public int getDuration()    { return duration; }

    public boolean isTaken(int slot) {
        return taken[slot];
    }

    public String getCustomer(int slot) {
        return customers[slot];
    }

    // The allowed way to save who booked a slot
    public void setCustomer(int slot, String customer) {
        customers[slot] = customer;
    }

    // From the interface: Open -> Taken. Refuses a bad or already taken slot.
    @Override
    public boolean book(int slot) {
        if (slot < 0 || slot >= taken.length || taken[slot]) {
            return false;
        }
        taken[slot] = true;
        lastSlot = slot;
        return true;
    }

    // From the interface: Taken -> Open again for the last booked slot
    @Override
    public void cancel() {
        if (lastSlot != -1) {
            taken[lastSlot] = false;
            customers[lastSlot] = null;
            lastSlot = -1;
        }
    }

    // ABSTRACT METHOD = no body here. BasicService and PremiumService MUST write their own.
    public abstract double computeFee();

    // Print the service and its slots. Children add their own label in front.
    public void showInfo() {
        System.out.printf("%s  %s  %d min  Base PHP %.2f%n", code, name, duration, baseFee);
        System.out.print("     Slots: ");
        for (int i = 0; i < SLOT_TIMES.length; i++) {
            String status = taken[i] ? "Taken" : "Open";
            System.out.print((i + 1) + ") " + SLOT_TIMES[i] + " " + status + "   ");
        }
        System.out.println();
    }
}
