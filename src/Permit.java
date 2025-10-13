import java.math.BigDecimal;
import java.util.List;

/**
 * Abstract base for all Parking Permits.
 *
 * Each permit publishes its base monthly rate as well as any program-specific
 * rate modifiers that should participate in the pricing pipeline.
 */
public abstract class Permit {
    private final BigDecimal baseMonthlyRate; // e.g., 45.00 for Resident, 35.00 for Commuter

    protected Permit(BigDecimal baseMonthlyRate) {
        this.baseMonthlyRate = baseMonthlyRate;
    }

    public BigDecimal getBaseMonthlyRate() {
        return baseMonthlyRate;
    }

    public abstract String getName();

    /**
     * Hook for subclasses to inject permit-program specific modifiers.
     *
     * @return ordered list of modifiers, default is empty.
     */
    public List<RateModifier> getProgramModifiers() {
        return List.of();
    }
}
