package EMI.Calculator.Model;

public class EmiConfig {
    // Allowed tenures in months
    public static final int[] ALLOWED_TENURES_MONTHS = {3, 6, 9, 12, 18, 24};

    // System-provided monthly interest rate (e.g., 0.01 = 1% per month)
    public static final double MONTHLY_INTEREST_RATE = 0.01;

    public static boolean isValidTenure(int tenureMonths) {
        for (int allowed : ALLOWED_TENURES_MONTHS) {
            if (allowed == tenureMonths) {
                return true;
            }
        }
        return false;
    }
}
    

