import java.util.Scanner;
import java.security.SecureRandom;

public class SimplePasswordGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        char[] small = {'a','b','c','d','e','f','g','h','i','j','k','l','m',
                        'n','o','p','q','r','s','t','u','v','w','x','y','z'};

        char[] capital = {'A','B','C','D','E','F','G','H','I','J','K','L','M',
                          'N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};

        int[] numbers = {0,1,2,3,4,5,6,7,8,9};

        System.out.print("Enter the password length: ");
        int length = scanner.nextInt();

        if (length < 3) {
            System.out.println("Password must be at least 3 characters long.");
            return;
        }

        char[] password = new char[length];

        password[0] = small[random.nextInt(small.length)];
        password[1] = capital[random.nextInt(capital.length)];
        password[2] = (char)(numbers[random.nextInt(numbers.length)] + '0');

        for (int i = 3; i < length; i++) {
            int choice = random.nextInt(3);
            if (choice == 0) {
                password[i] = small[random.nextInt(small.length)];
            } else if (choice == 1) {
                password[i] = capital[random.nextInt(capital.length)];
            } else {
                password[i] = (char)(numbers[random.nextInt(numbers.length)] + '0');
            }
        }

        for (int i = length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = password[i];
            password[i] = password[j];
            password[j] = temp;
        }

        System.out.print("The Generated Password is: ");
        for (int i = 0; i < length; i++) {
            System.out.print(password[i]);
        }

        System.out.println();
    }
}
