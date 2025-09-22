import java.math.BigDecimal;
import java.math.RoundingMode;

public class PermitCalculator {
    private static final BigDecimal CAMPUS_FEE_RATE = new BigDecimal("0.05"); // 5%

    public PermitBreakdown calculate(Permit permit, VehicleType vehicleType, boolean carpool, int months) {
        if (months < 1 || months > 12) {
            throw new IllegalArgumentException("Months must be between 1 and 12");
        }

        BigDecimal monthly = permit.monthlyRate(vehicleType, carpool);
        BigDecimal subtotal = monthly.multiply(new BigDecimal(months)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal campusFee = subtotal.multiply(CAMPUS_FEE_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(campusFee).setScale(2, RoundingMode.HALF_UP);

        return new PermitBreakdown(permit.getName(), vehicleType, carpool, months, monthly, subtotal, campusFee, total);
    }
}
