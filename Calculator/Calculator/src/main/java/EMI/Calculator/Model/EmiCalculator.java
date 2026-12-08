package EMI.Calculator.Model;

public class EmiCalculator {

    private final long principal;
    private final int tenureMonths;
    private final double monthlyRate;

    public EmiCalculator(long principal, int tenureMonths, double monthlyRate) {
        if (principal <= 0) {
            throw new IllegalArgumentException("Principal must be greater than zero.");
        }
        if (!EmiConfig.isValidTenure(tenureMonths)) {
            throw new IllegalArgumentException("Selected tenure is not supported.");
        }
        if (monthlyRate < 0) {
            throw new IllegalArgumentException("Monthly interest rate cannot be negative.");
        }

        this.principal = principal;
        this.tenureMonths = tenureMonths;
        this.monthlyRate = monthlyRate;
    }

    public double calculateMonthlyEmi() {
        if (monthlyRate == 0) {
            return (double) principal / tenureMonths;
        }
        double factor = Math.pow(1 + monthlyRate, tenureMonths);
        return (principal * monthlyRate * factor) / (factor - 1);
    }

    public double calculateTotalPayableAmount() {
        return calculateMonthlyEmi() * tenureMonths;
    }
}

