package algorithms_datastructures;

/**
 * Utility class for financial forecasting using recursive growth rates.
 *
 * <p>Given an initial investment and an array of growth rates (as decimal fractions,
 * e.g., 0.05 for 5%), the {@code predictFutureValue} method recursively applies each
 * rate to compute the projected value after all periods.
 */
public class FinancialForecast {

    /**
     * Recursively computes the future value.
     *
     * @param currentValue the value at the current step
     * @param growthRates  array of growth rates for each future period
     * @param index        current position in the growthRates array
     * @return the projected value after applying all remaining rates
     */
    public static double predictFutureValue(double currentValue, double[] growthRates, int index) {
        if (index >= growthRates.length) {
            return currentValue; // base case: no more periods
        }
        double nextValue = currentValue * (1 + growthRates[index]);
        return predictFutureValue(nextValue, growthRates, index + 1);
    }

    /**
     * Convenience wrapper that starts the recursion at index 0.
     *
     * @param initialValue initial investment amount
     * @param growthRates  array of growth rates for each period
     * @return projected future value
     */
    public static double forecast(double initialValue, double[] growthRates) {
        return predictFutureValue(initialValue, growthRates, 0);
    }

    /** Demonstration of the recursive forecast. */
    public static void main(String[] args) {
        double initial = 1000.0;
        double[] rates = {0.05, 0.04, 0.06, 0.03}; // 5%, 4%, 6%, 3% per period
        double result = forecast(initial, rates);
        System.out.printf("Initial: $%.2f, projected after %d periods: $%.2f%n",
                initial, rates.length, result);
    }
}
