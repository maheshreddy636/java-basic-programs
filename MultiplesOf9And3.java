import java.util.Scanner;

public class MultiplesOf9And3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        int[] multiples = new int[10];
        int count = 0;

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (numbers[i] % 9 == 0) {
                multiples[count] = numbers[i];
                count++;
            }
        }

        System.out.println("The numbers that are multiples of both 9 and 3:");
        for (int i = 0; i < count; i++) {
            if (i != count - 1) {
                System.out.print(multiples[i] + ",");
            } else {
                System.out.print(multiples[i]);
            }
        }

        System.out.println();
    }
}
