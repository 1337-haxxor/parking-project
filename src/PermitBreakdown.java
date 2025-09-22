import java.math.BigDecimal;

public class PermitBreakdown {
    public final String permitName;
    public final VehicleType vehicleType;
    public final boolean carpool;
    public final int months;
    public final BigDecimal monthlyRate;
    public final BigDecimal subtotal;
    public final BigDecimal campusFee;
    public final BigDecimal total;

    public PermitBreakdown(String permitName, VehicleType vehicleType, boolean carpool, int months,
            BigDecimal monthlyRate, BigDecimal subtotal, BigDecimal campusFee, BigDecimal total) {
        this.permitName = permitName;
        this.vehicleType = vehicleType;
        this.carpool = carpool;
        this.months = months;
        this.monthlyRate = monthlyRate;
        this.subtotal = subtotal;
        this.campusFee = campusFee;
        this.total = total;
    }
}
