public class Q8 {
    public static void main(String[] args) {
    
        // Quadratic Formula 
        double a = 1, b = 3, c = -4;
        double quadraticFormulaAddition = (
            (-b + Math.sqrt(
                (Math.pow(b, 2) - (4 * a * c))
            )) 
            / 2.0 * a
        );
        double quadraticFormulaSubtraction = (
            (-b - Math.sqrt(
                (Math.pow(b, 2) - (4 * a * c))
            )) 
            / 2.0 * a
        );

        System.out.printf("%.0f\n", quadraticFormulaAddition); // 1
        System.out.printf("%.0f", quadraticFormulaSubtraction); // -4
    }
}
