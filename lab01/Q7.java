public class Q7 {
    public static void main(String[] args) {
        double tempFahrenheit = 99; 
        double tempCelsuis = (tempFahrenheit - 32) * (5/9.0);

        System.out.printf("%.0f F is equal to %.2f C", tempFahrenheit, tempCelsuis);
    }
}
