public class OperatorExercise {
    public static void main(String[] args) {
        // --- Exercise 1: Operator Classification [cite: 313, 403] ---
        // 1. a + b             -> Arithmetic Operator [cite: 43]
        // 2. x >= y            -> Relational Operator [cite: 46]
        // 3. !finished         -> Logical/Unary Operator [cite: 44, 47]
        // 4. progress += 10    -> Assignment Operator [cite: 51]
        // 5. (condition)? a: b -> Conditional (Ternary) Operator [cite: 52]

        // --- Exercise 2: Type-Dependent Meaning of '+' [cite: 30, 405] ---
        
        // Example 1: Arithmetic Addition with numeric types [cite: 33, 64]
        int numSum = 10 + 20; 
        System.out.println("Numeric addition result: " + numSum); 

        // Example 2: String Concatenation [cite: 33, 64]
        String strConcat = "Tech" + "Corp";
        System.out.println("String concatenation result: " + strConcat); 
    }
}