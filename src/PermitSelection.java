import java.util.Objects;

/**
 * Immutable description of a user's permit request.
 */
public record PermitSelection(Permit permit, VehicleType vehicleType, boolean carpool, int months) {
    public PermitSelection {
        Objects.requireNonNull(permit, "permit");
        Objects.requireNonNull(vehicleType, "vehicleType");
        if (months < 1 || months > 12) {
            throw new IllegalArgumentException("Months must be between 1 and 12");
        }
    }
}
