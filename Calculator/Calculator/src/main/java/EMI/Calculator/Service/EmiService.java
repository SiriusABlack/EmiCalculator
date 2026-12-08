package EMI.Calculator.Service;


import EMI.Calculator.Model.EmiCalculator;
import EMI.Calculator.Model.EmiConfig;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

@Service
public class EmiService {

    public List<Integer> getAllowedTenures() {
        return Arrays.stream(EmiConfig.ALLOWED_TENURES_MONTHS)
                .boxed()
                .toList();
    }

    public EmiResponse calculate(long principal, int tenureMonths) {
        if (principal < 1000 || principal > 1_000_000) {
            throw new IllegalArgumentException("Principal must be between 1,000 and 1,000,000.");
        }

        EmiCalculator calculator = new EmiCalculator(
                principal,
                tenureMonths,
                EmiConfig.MONTHLY_INTEREST_RATE
        );

        double monthlyEmi = roundTwoDecimals(calculator.calculateMonthlyEmi());
        double totalPayable = roundTwoDecimals(calculator.calculateTotalPayableAmount());

        return new EmiResponse(principal, tenureMonths, monthlyEmi, totalPayable);
    }

    private double roundTwoDecimals(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public record EmiResponse(
            long principal,
            int tenureMonths,
            double monthlyEmi,
            double totalPayableAmount
    ) {}
}
