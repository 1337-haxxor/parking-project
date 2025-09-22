import java.math.BigDecimal;

public enum VehicleType {
    CAR(new BigDecimal("1.00")),
    SUV(new BigDecimal("1.15")),
    MOTORCYCLE(new BigDecimal("0.70"));

    private final BigDecimal multiplier;

    VehicleType(BigDecimal multiplier) {
        this.multiplier = multiplier;
    }

    public BigDecimal getMultiplier() {
        return multiplier;
    }
}
