// PremiumService is also a kind of Service, with bigger add-ons.
public class PremiumService extends Service {

    public PremiumService(String code, String name, double baseFee, int duration) {
        super(code, name, baseFee, duration);
    }

    // PremiumService's own version: base fee + PHP 50 premium products + PHP 30 priority fee
    @Override
    public double computeFee() {
        return getBaseFee() + 50 + 30;
    }

    // OVERRIDE: PremiumService prints itself its own way
    @Override
    public void showInfo() {
        System.out.print("[Premium] ");
        super.showInfo();
    }
}
