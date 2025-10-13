import java.math.BigDecimal;

/**
 * Applies the 10% carpool discount when applicable.
 */
public class CarpoolDiscountModifier implements RateModifier {
    private static final BigDecimal DISCOUNT = new BigDecimal("0.10");

    @Override
    public BigDecimal apply(BigDecimal currentRate, PermitSelection selection) {
        if (!selection.carpool()) {
            return currentRate;
        }
        return currentRate.multiply(BigDecimal.ONE.subtract(DISCOUNT));
    }
}
