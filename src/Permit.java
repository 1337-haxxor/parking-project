import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Abstract base for all Parking Permits.
 * Provides the algorithm to compute the monthly rate given vehicle and carpool
 * status, while allowing subclasses to inject program-specific adjustments
 * (e.g., commuter discount).
 */
public abstract class Permit {
    protected final BigDecimal baseMonthlyRate; // e.g., 45.00 for Resident, 35.00 for Commuter

    // Common discounts/fees used across the program
    protected static final BigDecimal TEN_PERCENT = new BigDecimal("0.10");

    protected Permit(BigDecimal baseMonthlyRate) {
        this.baseMonthlyRate = baseMonthlyRate;
    }

    public abstract String getName();

    /**
     * Subclasses can override to apply permit-program adjustments (e.g., commuter
     * incentive).
     * Default: no change.
     */
    protected BigDecimal applyProgramAdjustments(BigDecimal amount) {
        return amount;
    }

    /**
     * Compute the monthly rate based on base rate, vehicle type multiplier,
     * permit-program adjustments, and optional carpool discount (10%).
     */
    public BigDecimal monthlyRate(VehicleType vehicleType, boolean carpool) {
        BigDecimal amount = baseMonthlyRate.multiply(vehicleType.getMultiplier());
        amount = applyProgramAdjustments(amount);
        if (carpool) {
            amount = amount.multiply(BigDecimal.ONE.subtract(TEN_PERCENT));
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
