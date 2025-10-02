import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        System.out.print("Please enter your birth month (1 - 12): ");

        int birthMonth = inputReader.nextInt();

        if (birthMonth >= 1 && birthMonth <= 12) {

            System.out.println("Your birth month is: " + birthMonth);
        } else {

            System.out.println("You entered an incorrect month value: " + birthMonth);
        }

        inputReader.close();
    }
}
