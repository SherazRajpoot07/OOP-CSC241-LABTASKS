
import java.io.Serializable;

public class LescoBill implements Serializable {

    private static final long serialVersionUID = 1L;

    private String customerName;
    private int units;
    private double rate;
    private double totalBill;

    public LescoBill(String customerName,
                     int units, double rate) {

        this.customerName = customerName;
        this.units = units;
        this.rate = rate;

        this.totalBill = units * rate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getUnits() {
        return units;
    }

    public double getRate() {
        return rate;
    }

    public double getTotalBill() {
        return totalBill;
    }

    @Override
    public String toString() {

        return "Customer: " + customerName
                + "\nUnits: " + units
                + "\nRate: " + rate
                + "\nTotal Bill: Rs. " + totalBill;
    }
}
