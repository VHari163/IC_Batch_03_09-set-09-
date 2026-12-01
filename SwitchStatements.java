
import java.util.Scanner;

public class SwitchStatements {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== SWITCH STATEMENTS =====");
        System.out.println("1. Days in a Month");
        System.out.println("2. Area Calculator");
        System.out.println("3. Kilometer Conversion");
        System.out.println("4. Temperature Converter");
        System.out.println("5. Restaurant Bill");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                daysInMonth();
                break;

            case 2:
                areaCalculator();
                break;

            case 3:
                kilometerConversion();
                break;

            case 4:
                temperatureConverter();
                break;

            case 5:
                restaurantBill();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }

    // 1. Days in a Month
    static void daysInMonth() {

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 Days");
                break;

            case 2:
                System.out.println("28 Days");
                break;

            default:
                System.out.println("Invalid Month");
        }
    }

    // 2. Area Calculator
    static void areaCalculator() {

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();

                System.out.println("Area of Circle: "
                        + (3.14 * radius * radius));
                break;

            case 2:
                System.out.print("Enter length: ");
                double length = sc.nextDouble();

                System.out.print("Enter breadth: ");
                double breadth = sc.nextDouble();

                System.out.println("Area of Rectangle: "
                        + (length * breadth));
                break;

            case 3:
                System.out.print("Enter base: ");
                double base = sc.nextDouble();

                System.out.print("Enter height: ");
                double height = sc.nextDouble();

                System.out.println("Area of Triangle: "
                        + (0.5 * base * height));
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // 3. Kilometer Conversion
    static void kilometerConversion() {

        System.out.print("Enter distance in kilometers: ");
        double km = sc.nextDouble();

        System.out.println("1. Convert to Meters");
        System.out.println("2. Convert to Centimeters");
        System.out.println("3. Convert to Miles");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Meters: " + (km * 1000));
                break;

            case 2:
                System.out.println("Centimeters: " + (km * 100000));
                break;

            case 3:
                System.out.println("Miles: " + (km * 0.621371));
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // 4. Temperature Converter
    static void temperatureConverter() {

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Celsius: ");
                double celsius = sc.nextDouble();

                double fahrenheit = (celsius * 9 / 5) + 32;

                System.out.println("Fahrenheit: " + fahrenheit);
                break;

            case 2:
                System.out.print("Enter Fahrenheit: ");
                double f = sc.nextDouble();

                double c = (f - 32) * 5 / 9;

                System.out.println("Celsius: " + c);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // 5. Restaurant Bill
    static void restaurantBill() {

        System.out.println("===== RESTAURANT MENU =====");
        System.out.println("1. Idly       - Rs. 30");
        System.out.println("2. Dosa       - Rs. 50");
        System.out.println("3. Poori      - Rs. 40");
        System.out.println("4. Meals      - Rs. 100");
        System.out.println("5. Biryani    - Rs. 150");

        System.out.print("Enter food item number: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int price;

        if (quantity <= 0) {
            System.out.println("Invalid Quantity");
            return;
        }

        switch (choice) {

            case 1:
                price = 30;
                break;

            case 2:
                price = 50;
                break;

            case 3:
                price = 40;
                break;

            case 4:
                price = 100;
                break;

            case 5:
                price = 150;
                break;

            default:
                System.out.println("Invalid Food Choice");
                return;
        }

        int total = price * quantity;

        System.out.println("Price per Item: Rs. " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Rs. " + total);
    }
}
