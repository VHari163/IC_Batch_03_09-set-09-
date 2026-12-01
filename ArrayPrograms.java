
import java.util.Scanner;
import java.util.Arrays;

public class ArrayPrograms {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== BASIC ARRAY PROGRAMS =====");
        System.out.println("1. Sum of Even Index Elements");
        System.out.println("2. Average of Positive Numbers");
        System.out.println("3. Count Zero Elements");
        System.out.println("4. Copy One Array into Another");
        System.out.println("5. Merge Two Arrays");
        System.out.println("6. Frequency of an Element");
        System.out.println("7. Find Duplicate Elements");
        System.out.println("8. Rotate Array Left by One Position");
        System.out.println("9. Common Elements Between Two Arrays");
        System.out.println("10. Separate Positive and Negative Elements");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                sumEvenIndexes();
                break;

            case 2:
                averagePositive();
                break;

            case 3:
                countZeros();
                break;

            case 4:
                copyArray();
                break;

            case 5:
                mergeArrays();
                break;

            case 6:
                frequencyElement();
                break;

            case 7:
                duplicateElements();
                break;

            case 8:
                rotateLeft();
                break;

            case 9:
                commonElements();
                break;

            case 10:
                separatePositiveNegative();
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }

    // Method to read an array
    static int[] readArray() {

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid Array Size");
            return new int[0];
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        return arr;
    }

    // 1. Sum of Elements at Even Indexes
    static void sumEvenIndexes() {

        int[] arr = readArray();

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            if (i % 2 == 0) {
                sum = sum + arr[i];
            }
        }

        System.out.println("Sum of Even Index Elements: " + sum);
    }

    // 2. Average of Positive Numbers
    static void averagePositive() {

        int[] arr = readArray();

        int sum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {

                sum = sum + arr[i];
                count++;
            }
        }

        if (count > 0) {

            double average = (double) sum / count;

            System.out.println("Average of Positive Numbers: " + average);

        } else {

            System.out.println("No Positive Numbers Found");
        }
    }

    // 3. Count Zero Elements
    static void countZeros() {

        int[] arr = readArray();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                count++;
            }
        }

        System.out.println("Number of Zero Elements: " + count);
    }

    // 4. Copy One Array into Another
    static void copyArray() {

        int[] arr = readArray();

        int[] copy = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {

            copy[i] = arr[i];
        }

        System.out.println("Original Array: " + Arrays.toString(arr));
        System.out.println("Copied Array: " + Arrays.toString(copy));
    }

    // 5. Merge Two Arrays
    static void mergeArrays() {

        System.out.println("Enter First Array:");
        int[] arr1 = readArray();

        System.out.println("Enter Second Array:");
        int[] arr2 = readArray();

        int[] merged = new int[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {

            merged[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {

            merged[arr1.length + i] = arr2[i];
        }

        System.out.println("Merged Array: " + Arrays.toString(merged));
    }

    // 6. Frequency of a Given Element
    static void frequencyElement() {

        int[] arr = readArray();

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                count++;
            }
        }

        System.out.println("Frequency of " + key + ": " + count);
    }

    // 7. Find Duplicate Elements
    static void duplicateElements() {

        int[] arr = readArray();

        boolean found = false;

        System.out.println("Duplicate Elements:");

        for (int i = 0; i < arr.length; i++) {

            boolean alreadyPrinted = false;

            // Check whether this element appeared earlier
            for (int k = 0; k < i; k++) {

                if (arr[i] == arr[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            // Check whether this element appears again
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {

                    System.out.print(arr[i] + " ");
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("No Duplicate Elements");
        }
    }

    // 8. Rotate Array One Position to the Left
    static void rotateLeft() {

        int[] arr = readArray();

        if (arr.length == 0) {
            System.out.println("Array is Empty");
            return;
        }

        int first = arr[0];

        for (int i = 0; i < arr.length - 1; i++) {

            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = first;

        System.out.println("Array After Left Rotation: "
                + Arrays.toString(arr));
    }

    // 9. Common Elements Between Two Arrays
    static void commonElements() {

        System.out.println("Enter First Array:");
        int[] arr1 = readArray();

        System.out.println("Enter Second Array:");
        int[] arr2 = readArray();

        boolean found = false;

        System.out.println("Common Elements:");

        for (int i = 0; i < arr1.length; i++) {

            boolean alreadyPrinted = false;

            // Avoid printing the same common element again
            for (int k = 0; k < i; k++) {

                if (arr1[i] == arr1[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {

                    System.out.print(arr1[i] + " ");
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("No Common Elements");
        }
    }

    // 10. Separate Positive and Negative Elements
    static void separatePositiveNegative() {

        int[] arr = readArray();

        int positiveCount = 0;
        int negativeCount = 0;

        // Count positive and negative elements
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {
                positiveCount++;
            } else if (arr[i] < 0) {
                negativeCount++;
            }
        }

        int[] positive = new int[positiveCount];
        int[] negative = new int[negativeCount];

        int p = 0;
        int n = 0;

        // Store elements in separate arrays
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {

                positive[p] = arr[i];
                p++;

            } else if (arr[i] < 0) {

                negative[n] = arr[i];
                n++;
            }
        }

        System.out.println("Positive Elements: "
                + Arrays.toString(positive));

        System.out.println("Negative Elements: "
                + Arrays.toString(negative));
    }
}
