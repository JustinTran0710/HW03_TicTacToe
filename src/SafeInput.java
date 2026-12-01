import java.util.Scanner;

public class SafeInput
{

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        //Declarations
        String yn = "";
        String trash = "";

        while (true) {
            System.out.println(prompt);
            yn = pipe.next();
            pipe.nextLine();

            if (yn.equalsIgnoreCase("yes") || yn.equalsIgnoreCase("y")) {
                return true;
            } else if (yn.equalsIgnoreCase("no") || yn.equalsIgnoreCase("n")) {
                return false;
            } else {
                System.out.println("Invalid input! Please enter it again.");
            }
        }

    }
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        //Declarations
        int num = 0;
        String trash = "";

        while (true) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt()) {
                num = pipe.nextInt();
                pipe.nextLine();

                if (num >= low && num <= high) {
                    return num;
                } else {
                    System.out.println("Invalid input! Please enter a number between " + low + " and " + high + ".");
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Invalid input! Please enter an integer.");
            }
        }
    }
}
