public class SmartMeterDemo {
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("M001", 100);
        System.out.println("Dispensed: " + meter.recordConsumption(3)); // 150 cost > 100 credit
        System.out.println("Valve open? " + meter.isValveOpen());

        meter.loadToken(200);
        System.out.println("After token, valve open? " + meter.isValveOpen());
        System.out.println("Balance: " + meter.getCreditBalance());
    }
}
