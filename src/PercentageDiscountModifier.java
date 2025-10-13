import java.math.BigDecimal;

/**
 * Applies a percentage-based discount to the running rate.
 */
public class PercentageDiscountModifier implements RateModifier {
    private final BigDecimal percentage;

    public PercentageDiscountModifier(BigDecimal percentage) {
        if (percentage == null) {
            throw new IllegalArgumentException("percentage cannot be null");
        }
        if (percentage.compareTo(BigDecimal.ZERO) < 0 || percentage.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("percentage must be between 0 and 1 inclusive");
        }
        this.percentage = percentage;
    }

    @Override
    public BigDecimal apply(BigDecimal currentRate, PermitSelection selection) {
        if (percentage.compareTo(BigDecimal.ZERO) == 0) {
            return currentRate;
        }
        return currentRate.multiply(BigDecimal.ONE.subtract(percentage));
    }

    public BigDecimal percentage() {
        return percentage;
    }
}
