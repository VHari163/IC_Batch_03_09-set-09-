
import java.util.Scanner;

public class PatternPrograms {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== PATTERN PROGRAMS =====");
        System.out.println("46. Binary Number Pattern");
        System.out.println("47. Alphabet Pattern");
        System.out.println("48. Reverse Number Pattern");
        System.out.println("49. Pyramid Number Pattern");
        System.out.println("50. Hollow Square Pattern");

        System.out.print("Enter your choice (46-50): ");
        int choice = sc.nextInt();

        switch (choice) {

            case 46:
                binaryPattern();
                break;

            case 47:
                alphabetPattern();
                break;

            case 48:
                reverseNumberPattern();
                break;

            case 49:
                pyramidPattern();
                break;

            case 50:
                hollowSquarePattern();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }

    // 46. Binary Number Pattern
    static void binaryPattern() {

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print((i + j) % 2);
            }

            System.out.println();
        }
    }

    // 47. Alphabet Pattern
    static void alphabetPattern() {

        for (int i = 1; i <= 5; i++) {

            for (int j = 0; j < i; j++) {

                System.out.print((char) ('A' + j));
            }

            System.out.println();
        }
    }

    // 48. Reverse Number Pattern
    static void reverseNumberPattern() {

        for (int i = 5; i >= 1; i--) {

            for (int j = i; j >= 1; j--) {

                System.out.print(j);
            }

            System.out.println();
        }
    }

    // 49. Pyramid Number Pattern
    static void pyramidPattern() {

        for (int i = 1; i <= 5; i++) {

            // Print spaces
            for (int j = 5; j > i; j--) {

                System.out.print(" ");
            }

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {

                System.out.print(j);
            }

            // Print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {

                System.out.print(j);
            }

            System.out.println();
        }
    }

    // 50. Hollow Square Pattern
    static void hollowSquarePattern() {

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 5; j++) {

                if (i == 1 || i == 5 ||
                    j == 1 || j == 5) {

                    System.out.print("*");
                } else {

                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
