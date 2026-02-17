import java.util.Scanner;
public class calculater {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();
        System.out.println("Enter second number:");
        int num2 = scanner.nextInt();

        int product = num1 * num2;
        int quotient = num1 / num2;
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        scanner.close();

        int sum = num1 + num2;
        int difference = num1 - num2;
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);


        int power = 1;
        for (int i = 1; i<= num2; i++){
            power = power * num1;
        }
        System.out.println("Power result: " +power );

        scanner.close();






    }


}

