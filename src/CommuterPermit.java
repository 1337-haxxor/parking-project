import java.math.BigDecimal;
import java.util.List;

public class CommuterPermit extends Permit {
    public static final BigDecimal COMMUTER_BASE = new BigDecimal("35.00");
    private static final RateModifier COMMUTER_DISCOUNT = new PercentageDiscountModifier(new BigDecimal("0.15"));

    public CommuterPermit() {
        super(COMMUTER_BASE);
    }

    @Override
    public String getName() {
        return "Commuter Permit";
    }

    @Override
    public List<RateModifier> getProgramModifiers() {
        return List.of(COMMUTER_DISCOUNT);
    }
}
