import java.math.BigDecimal;

public class PricingPipelineTest {
    public static void main(String[] args) {
        PermitCalculator calculator = new PermitCalculator();

        expectMonthly("Resident car", calculator, new ResidentPermit(), VehicleType.CAR, false, 1,
                new BigDecimal("45.00"));
        expectMonthly("Resident SUV", calculator, new ResidentPermit(), VehicleType.SUV, false, 1,
                new BigDecimal("51.75"));
        expectMonthly("Commuter car", calculator, new CommuterPermit(), VehicleType.CAR, false, 1,
                new BigDecimal("29.75"));
        expectMonthly("Commuter carpool", calculator, new CommuterPermit(), VehicleType.CAR, true, 1,
                new BigDecimal("26.78"));
        expectMonthly("Motorcycle carpool", calculator, new ResidentPermit(), VehicleType.MOTORCYCLE, true, 1,
                new BigDecimal("28.35"));

        expectInvalidMonths(calculator, new ResidentPermit(), VehicleType.CAR, false, 0);
        expectInvalidMonths(calculator, new ResidentPermit(), VehicleType.CAR, false, 13);

        System.out.println("All pricing pipeline checks passed.");
    }

    private static void expectMonthly(String label, PermitCalculator calculator, Permit permit, VehicleType vehicle,
            boolean carpool, int months, BigDecimal expected) {
        PermitBreakdown breakdown = calculator.calculate(permit, vehicle, carpool, months);
        if (breakdown.monthlyRate.compareTo(expected) != 0) {
            throw new AssertionError(
                    label + " expected $" + expected + " but was $" + breakdown.monthlyRate);
        }
    }

    private static void expectInvalidMonths(PermitCalculator calculator, Permit permit, VehicleType vehicle,
            boolean carpool, int months) {
        try {
            calculator.calculate(permit, vehicle, carpool, months);
            throw new AssertionError("Expected IllegalArgumentException for months=" + months);
        } catch (IllegalArgumentException expected) {
            // pass
        }
    }
}
