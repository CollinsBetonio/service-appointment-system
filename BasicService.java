// "extends Service" = BasicService is a kind of Service (INHERITANCE).
public class BasicService extends Service {

    public BasicService(String code, String name, double baseFee, int duration) {
        super(code, name, baseFee, duration);   // send the values up to Service
    }

    // BasicService's own version: base fee + PHP 20 booking fee
    @Override
    public double computeFee() {
        return getBaseFee() + 20;
    }

    // OVERRIDE: BasicService prints itself its own way
    @Override
    public void showInfo() {
        System.out.print("[Basic]   ");
        super.showInfo();   // reuse the parent's printing
    }
}
