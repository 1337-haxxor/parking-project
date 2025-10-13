import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class PermitCalculator {
    private static final BigDecimal CAMPUS_FEE_RATE = new BigDecimal("0.05"); // 5%
    private final RateModifier vehicleModifier = new VehicleRateModifier();
    private final RateModifier carpoolModifier = new CarpoolDiscountModifier();

    public PermitBreakdown calculate(Permit permit, VehicleType vehicleType, boolean carpool, int months) {
        PermitSelection selection = new PermitSelection(permit, vehicleType, carpool, months);
        BigDecimal monthly = buildPipeline(selection).execute(selection);
        BigDecimal subtotal = monthly.multiply(new BigDecimal(selection.months())).setScale(2, RoundingMode.HALF_UP);
        BigDecimal campusFee = subtotal.multiply(CAMPUS_FEE_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(campusFee).setScale(2, RoundingMode.HALF_UP);

        return new PermitBreakdown(permit.getName(), vehicleType, carpool, months, monthly, subtotal, campusFee, total);
    }

    private PricingPipeline buildPipeline(PermitSelection selection) {
        List<RateModifier> modifiers = new ArrayList<>();
        modifiers.add(vehicleModifier);
        modifiers.addAll(selection.permit().getProgramModifiers());
        modifiers.add(carpoolModifier);
        return new PricingPipeline(modifiers);
    }
}
