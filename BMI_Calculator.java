import java.util.InputMismatchException;
import java.util.Scanner;

public class BMICalculator {

    // Function to calculate BMI
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    // Function to classify BMI
    public static String classifyBMI(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            return "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obesity";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your weight in kilograms: ");
            double weight = scanner.nextDouble();

            System.out.print("Enter your height in meters: ");
            double height = scanner.nextDouble();

            double bmi = calculateBMI(weight, height);
            String category = classifyBMI(bmi);

            System.out.printf("Your BMI is: %.2f%n", bmi);
            System.out.println("You are classified as: " + category);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter numerical values for weight and height.");
        } finally {
            scanner.close();
        }
    }
}
