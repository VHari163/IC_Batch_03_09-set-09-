
import java.util.Scanner;

public class LoopingStatements {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== LOOPING STATEMENTS =====");
        System.out.println("1. Numbers Divisible by 3");
        System.out.println("2. Product of Digits");
        System.out.println("3. First and Last Digit");
        System.out.println("4. Count Even and Odd Digits");
        System.out.println("5. Squares from 1 to N");
        System.out.println("6. Cubes from 1 to N");
        System.out.println("7. Sum of Odd Numbers");
        System.out.println("8. Power Without Math.pow()");
        System.out.println("9. Sum Until Zero");
        System.out.println("10. Multiples in Reverse Order");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                divisibleByThree();
                break;

            case 2:
                productOfDigits();
                break;

            case 3:
                firstAndLastDigit();
                break;

            case 4:
                countEvenOddDigits();
                break;

            case 5:
                printSquares();
                break;

            case 6:
                printCubes();
                break;

            case 7:
                sumOfOddNumbers();
                break;

            case 8:
                calculatePower();
                break;

            case 9:
                sumUntilZero();
                break;

            case 10:
                reverseMultiples();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }

    // 1. Numbers Divisible by 3
    static void divisibleByThree() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
    }

    // 2. Product of Digits
    static void productOfDigits() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        num = Math.abs(num);

        int product = 1;

        if (num == 0) {
            product = 0;
        }

        while (num > 0) {

            int digit = num % 10;

            product = product * digit;

            num = num / 10;
        }

        System.out.println("Product of Digits: " + product);
    }

    // 3. First and Last Digit
    static void firstAndLastDigit() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        num = Math.abs(num);

        int last = num % 10;
        int first = num;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First Digit: " + first);
        System.out.println("Last Digit: " + last);
    }

    // 4. Count Even and Odd Digits
    static void countEvenOddDigits() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        num = Math.abs(num);

        int even = 0;
        int odd = 0;

        if (num == 0) {
            even = 1;
        }

        while (num > 0) {

            int digit = num % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            num = num / 10;
        }

        System.out.println("Even Digits: " + even);
        System.out.println("Odd Digits: " + odd);
    }

    // 5. Squares from 1 to N
    static void printSquares() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println(i + " Square = " + (i * i));
        }
    }

    // 6. Cubes from 1 to N
    static void printCubes() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println(i + " Cube = " + (i * i * i));
        }
    }

    // 7. Sum of Odd Numbers
    static void sumOfOddNumbers() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum of Odd Numbers: " + sum);
    }

    // 8. Power Without Math.pow()
    static void calculatePower() {

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        System.out.print("Enter exponent (non-negative): ");
        int exponent = sc.nextInt();

        if (exponent < 0) {
            System.out.println("Negative exponent is not supported");
            return;
        }

        long result = 1;

        for (int i = 1; i <= exponent; i++) {

            result = result * base;
        }

        System.out.println("Power: " + result);
    }

    // 9. Sum Until Zero
    static void sumUntilZero() {

        int num;
        int sum = 0;

        do {

            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();

            sum = sum + num;

        } while (num != 0);

        System.out.println("Total Sum: " + sum);
    }

    // 10. Multiples in Reverse Order
    static void reverseMultiples() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {

            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
