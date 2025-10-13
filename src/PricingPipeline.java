import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Applies a sequence of {@link RateModifier} instances to transform a permit's
 * base rate into the final monthly rate.
 */
public class PricingPipeline {
    private final List<RateModifier> modifiers;

    public PricingPipeline(List<RateModifier> modifiers) {
        if (modifiers == null) {
            throw new IllegalArgumentException("modifiers cannot be null");
        }
        this.modifiers = List.copyOf(modifiers);
    }

    public BigDecimal execute(PermitSelection selection) {
        BigDecimal rate = selection.permit().getBaseMonthlyRate();
        for (RateModifier modifier : modifiers) {
            rate = modifier.apply(rate, selection);
        }
        return rate.setScale(2, RoundingMode.HALF_UP);
    }
}
