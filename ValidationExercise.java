public class ValidationExercise {

    /**
     * Exercise 3: Validation of Input [cite: 406]
     * This method calculates monthly cost based on employees and salary.
     */
    public static int calculateMonthlyCost(int employees, int salary) {
        // Validate that employees is greater than zero [cite: 322, 406]
        if (employees <= 0) {
            throw new IllegalArgumentException("Employees must be greater than zero.");
        }
        
        // Validate that salary is not negative [cite: 322, 406]
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        
        return employees * salary;
    }

    /**
     * Exercise 5: Preconditions [cite: 408]
     * Precondition: The divisor 'b' must not be zero to avoid an ArithmeticException[cite: 329].
     */
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor must not be zero.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        // --- Exercise 4: Catching Exceptions [cite: 407] ---
        try {
            // Attempt to call the method with invalid input [cite: 357]
            int cost = calculateMonthlyCost(0, 5000); 
            System.out.println("Total Cost: " + cost);
        } catch (IllegalArgumentException e) {
            // Handle the exception and print the specific message [cite: 356, 360]
            System.out.println("Validation failed: " + e.getMessage());
        }

        // Testing Exercise 5
        try {
            System.out.println("Division result: " + divide(10.0, 2.0));
            // This will trigger the exception
            System.out.println("Division result: " + divide(10.0, 0.0));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // This block always runs regardless of an exception [cite: 364]
            System.out.println("Validation check complete.");
        }
    }
}