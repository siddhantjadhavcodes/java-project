import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;
        double num1 = 0;
        double num2 = 0;
        double result = 0;
        int count = 0;

        while (choice != 8) {
            System.out.println("Welcome To Java Calculator");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Square Root");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice : ");
            try {
                choice = sc.nextInt();

                if (choice >= 1 && choice <= 7) {
                    if (choice == 7) {
                        System.out.print("Enter a Number : ");
                        num1 = sc.nextDouble();
                    } else {
                        System.out.print("Enter First Number : ");
                        num1 = sc.nextDouble();
                        System.out.print("Enter Second Number : ");
                        num2 = sc.nextDouble();
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("Error : Please Enter A Valid Number !");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    result = num1 + num2;
                    System.out.println("Addition : " + result);
                    count++;
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Subtraction : " + result);
                    count++;
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Multiplication : " + result);
                    count++;
                    break;

                case 4:
                    try {
                        if (num2 == 0) {
                            throw new ArithmeticException("Cannot Divide By Zero");
                        }
                        result = num1 / num2;
                        System.out.println("Division : " + result);
                        count++;
                    } catch (ArithmeticException e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        if (num2 == 0) {
                            throw new ArithmeticException("Cannot Divide By Zero");
                        }
                        result = num1 % num2;
                        System.out.println("Modulus : " + result);
                        count++;
                    } catch (ArithmeticException e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 6:
                    result = Math.pow(num1, num2);
                    System.out.println("Power :  " + result);
                    count++;
                    break;

                case 7:
                    try {
                        if (num1 < 0) {
                            throw new ArithmeticException("Cannot take square root of a negative number");

                        }
                        result = Math.sqrt(num1);
                        System.out.println("Square Root : " + result);
                        count++;
                    } catch (ArithmeticException e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;
                default:
                    if (choice != 8) {
                        System.out.println("Error: Invalid choice. Pick a number from 1 to 8");

                    }
                    break;
            }

        }

        System.out.println("Successful operations : " + count);

        sc.close();

    }
}