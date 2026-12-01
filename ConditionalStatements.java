
import java.util.Scanner;

public class ConditionalStatements {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== CONDITIONAL STATEMENTS =====");
        System.out.println("1. Driving License Eligibility");
        System.out.println("2. Character Type");
        System.out.println("3. Middle Value Among Three Numbers");
        System.out.println("4. Valid Triangle");
        System.out.println("5. Triangle Type");
        System.out.println("6. Electricity Bill");
        System.out.println("7. Exam Eligibility");
        System.out.println("8. Number of Digits");
        System.out.println("9. Employee Bonus");
        System.out.println("10. Days in a Month");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                drivingLicense();
                break;

            case 2:
                characterType();
                break;

            case 3:
                middleValue();
                break;

            case 4:
                validTriangle();
                break;

            case 5:
                triangleType();
                break;

            case 6:
                electricityBill();
                break;

            case 7:
                examEligibility();
                break;

            case 8:
                numberOfDigits();
                break;

            case 9:
                employeeBonus();
                break;

            case 10:
                monthDays();
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }

    // 1. Driving License Eligibility
    static void drivingLicense() {

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible for Driving License");
        } else {
            System.out.println("Not Eligible for Driving License");
        }
    }

    // 2. Character Type
    static void characterType() {

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase Letter");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase Letter");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }
    }

    // 3. Middle Value Among Three Different Numbers
    static void middleValue() {

        System.out.print("Enter three different numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if ((a > b && a < c) || (a < b && a > c)) {
            System.out.println("Middle Value: " + a);
        } else if ((b > a && b < c) || (b < a && b > c)) {
            System.out.println("Middle Value: " + b);
        } else {
            System.out.println("Middle Value: " + c);
        }
    }

    // 4. Valid Triangle
    static void validTriangle() {

        System.out.print("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 &&
            a + b > c && a + c > b && b + c > a) {

            System.out.println("Valid Triangle");

        } else {
            System.out.println("Invalid Triangle");
        }
    }

    // 5. Triangle Type
    static void triangleType() {

        System.out.print("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {

            System.out.println("Invalid Triangle");

        } else if (a == b && b == c) {

            System.out.println("Equilateral Triangle");

        } else if (a == b || b == c || a == c) {

            System.out.println("Isosceles Triangle");

        } else {

            System.out.println("Scalene Triangle");
        }
    }

    // 6. Electricity Bill
    static void electricityBill() {

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        double bill;

        if (units < 0) {
            System.out.println("Invalid Units");
            return;
        }

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        System.out.println("Electricity Bill: Rs. " + bill);
    }

    // 7. Exam Eligibility
    static void examEligibility() {

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        if (attendance < 0 || attendance > 100) {
            System.out.println("Invalid Attendance");
        } else if (attendance >= 75) {
            System.out.println("Eligible for Exam");
        } else {
            System.out.println("Not Eligible for Exam");
        }
    }

    // 8. Number of Digits
    static void numberOfDigits() {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int n = Math.abs(num);

        if (n >= 10 && n <= 99) {
            System.out.println("Two-Digit Number");
        } else if (n >= 100 && n <= 999) {
            System.out.println("Three-Digit Number");
        } else if (n >= 1000) {
            System.out.println("More Than Three-Digit Number");
        } else {
            System.out.println("One-Digit Number");
        }
    }

    // 9. Employee Bonus
    static void employeeBonus() {

        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();

        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        double bonus;

        if (years < 0 || salary < 0) {
            System.out.println("Invalid Input");
            return;
        }

        if (years >= 10) {
            bonus = salary * 0.20;
        } else if (years >= 5) {
            bonus = salary * 0.10;
        } else if (years >= 2) {
            bonus = salary * 0.05;
        } else {
            bonus = 0;
        }

        System.out.println("Bonus Amount: Rs. " + bonus);
        System.out.println("Total Salary: Rs. " + (salary + bonus));
    }

    // 10. Days in a Month
    static void monthDays() {

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        if (month == 2) {
            System.out.println("February has 28 or 29 days");
        } else if (month == 4 || month == 6 ||
                   month == 9 || month == 11) {
            System.out.println("Month has 30 days");
        } else if (month >= 1 && month <= 12) {
            System.out.println("Month has 31 days");
        } else {
            System.out.println("Invalid Month");
        }
    }
}
