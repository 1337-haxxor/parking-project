import java.math.BigDecimal;

/**
 * Applies the multiplier associated with the chosen vehicle type.
 */
public class VehicleRateModifier implements RateModifier {
    @Override
    public BigDecimal apply(BigDecimal currentRate, PermitSelection selection) {
        return currentRate.multiply(selection.vehicleType().getMultiplier());
    }
}
