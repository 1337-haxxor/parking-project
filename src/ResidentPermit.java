import java.math.BigDecimal;

public class ResidentPermit extends Permit {
    public static final BigDecimal RESIDENT_BASE = new BigDecimal("45.00");

    public ResidentPermit() {
        super(RESIDENT_BASE);
    }

    @Override
    public String getName() {
        return "Resident Permit";
    }
}
