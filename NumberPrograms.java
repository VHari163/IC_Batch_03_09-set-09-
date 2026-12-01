
import java.util.Scanner;

public class NumberPrograms {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== NUMBER BASED PROGRAMS =====");
        System.out.println("1. Neon Number");
        System.out.println("2. Automorphic Number");
        System.out.println("3. Harshad Number");
        System.out.println("4. Spy Number");
        System.out.println("5. Duck Number");
        System.out.println("6. Difference Between Largest and Smallest Digit");
        System.out.println("7. Armstrong Numbers Between 1 and 1000");
        System.out.println("8. Sum of Proper Factors");
        System.out.println("9. Amicable Numbers");
        System.out.println("10. Nth Prime Number");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                neonNumber();
                break;

            case 2:
                automorphicNumber();
                break;

            case 3:
                harshadNumber();
                break;

            case 4:
                spyNumber();
                break;

            case 5:
                duckNumber();
                break;

            case 6:
                digitDifference();
                break;

            case 7:
                armstrongNumbers();
                break;

            case 8:
                sumOfFactors();
                break;

            case 9:
                amicableNumbers();
                break;

            case 10:
                nthPrimeNumber();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }

    // 1. Neon Number
    static void neonNumber() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers are not supported");
            return;
        }

        int square = num * num;
        int sum = 0;

        while (square > 0) {

            int digit = square % 10;
            sum = sum + digit;
            square = square / 10;
        }

        if (sum == num) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not a Neon Number");
        }
    }

    // 2. Automorphic Number
    static void automorphicNumber() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers are not supported");
            return;
        }

        int square = num * num;
        int temp = num;
        int divisor = 1;

        while (temp > 0) {
            divisor = divisor * 10;
            temp = temp / 10;
        }

        if (square % divisor == num) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not an Automorphic Number");
        }
    }

    // 3. Harshad Number
    static void harshadNumber() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Enter a positive number");
            return;
        }

        int temp = num;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        if (num % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }
    }

    // 4. Spy Number
    static void spyNumber() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Negative numbers are not supported");
            return;
        }

        int temp = num;
        int sum = 0;
        int product = 1;

        if (num == 0) {
            product = 0;
        }

        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + digit;
            product = product * digit;

            temp = temp / 10;
        }

        if (sum == product) {
            System.out.println("Spy Number");
        } else {
            System.out.println("Not a Spy Number");
        }
    }

    // 5. Duck Number
    static void duckNumber() {

        System.out.print("Enter a number: ");
        String num = sc.next();

        boolean isDuck = false;

        if (num.charAt(0) == '0') {
            System.out.println("Not a Duck Number");
            return;
        }

        for (int i = 1; i < num.length(); i++) {

            if (num.charAt(i) == '0') {
                isDuck = true;
                break;
            }
        }

        if (isDuck) {
            System.out.println("Duck Number");
        } else {
            System.out.println("Not a Duck Number");
        }
    }

    // 6. Difference Between Largest and Smallest Digit
    static void digitDifference() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        num = Math.abs(num);

        int largest = 0;
        int smallest = 9;

        if (num == 0) {
            largest = 0;
            smallest = 0;
        }

        while (num > 0) {

            int digit = num % 10;

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            num = num / 10;
        }

        System.out.println("Largest Digit: " + largest);
        System.out.println("Smallest Digit: " + smallest);
        System.out.println("Difference: " + (largest - smallest));
    }

    // 7. Armstrong Numbers Between 1 and 1000
    static void armstrongNumbers() {

        System.out.println("Armstrong Numbers from 1 to 1000:");

        for (int num = 1; num <= 1000; num++) {

            int temp = num;
            int digits = 0;
            int sum = 0;

            int count = temp;

            while (count > 0) {
                digits++;
                count = count / 10;
            }

            while (temp > 0) {

                int digit = temp % 10;

                int power = 1;

                for (int i = 1; i <= digits; i++) {
                    power = power * digit;
                }

                sum = sum + power;
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.print(num + " ");
            }
        }

        System.out.println();
    }

    // 8. Sum of Proper Factors
    static void sumOfFactors() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Enter a positive number");
            return;
        }

        int sum = 0;

        for (int i = 1; i < num; i++) {

            if (num % i == 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum of Proper Factors: " + sum);
    }

    // 9. Amicable Numbers
    static void amicableNumbers() {

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a <= 0 || b <= 0 || a == b) {
            System.out.println("Enter two different positive numbers");
            return;
        }

        int sum1 = 0;
        int sum2 = 0;

        for (int i = 1; i < a; i++) {

            if (a % i == 0) {
                sum1 = sum1 + i;
            }
        }

        for (int i = 1; i < b; i++) {

            if (b % i == 0) {
                sum2 = sum2 + i;
            }
        }

        if (sum1 == b && sum2 == a) {
            System.out.println("Amicable Numbers");
        } else {
            System.out.println("Not Amicable Numbers");
        }
    }

    // 10. Nth Prime Number
    static void nthPrimeNumber() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive value");
            return;
        }

        int count = 0;
        int num = 1;

        while (count < n) {

            num++;

            boolean isPrime = true;

            for (int i = 2; i <= num / i; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                count++;
            }
        }

        System.out.println("The " + n + "th Prime Number: " + num);
    }
}
