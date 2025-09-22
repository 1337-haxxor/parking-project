import java.math.BigDecimal;

public class CommuterPermit extends Permit {
    public static final BigDecimal COMMUTER_BASE = new BigDecimal("35.00");
    private static final BigDecimal COMMUTER_DISCOUNT = new BigDecimal("0.15"); // 15%

    public CommuterPermit() {
        super(COMMUTER_BASE);
    }

    @Override
    public String getName() {
        return "Commuter Permit";
    }

    @Override
    protected BigDecimal applyProgramAdjustments(BigDecimal amount) {
        // Automatic 15% discount for commuter incentive
        return amount.multiply(BigDecimal.ONE.subtract(COMMUTER_DISCOUNT));
    }
}
