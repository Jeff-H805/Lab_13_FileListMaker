import java.util.Scanner;

public class SafeInput {
    /**
     * Get a non-zero length string from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return A non-empty String
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {

        String retString = "";

        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
            if (retString.isEmpty()) {
                System.out.println("You must enter at least one character. Please try again.");
            }

        } while (retString.isEmpty());

        return retString;
    }

    /**
     * Get an integer from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return any integer
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                done = true;
            } else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retInt;
    }


    /**
     * Get any double from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return any double
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                done = true;
            } else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }

    /**
     * Get an integer within a specific range from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @param low    low end of the range (inclusive)
     * @param high   high end of the range (inclusive)
     * @return an integer within the specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + low + " - " + high + "] : ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the new line from the buffer
                if (retVal < low || retVal > high) {
                    System.out.println("Your input is out of range. Please try again.");
                } else {
                    done = true;
                }
            } else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }


    /**
     * Get an double within a specific range from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @param low    low end of the range (inclusive)
     * @param high   high end of the range (inclusive)
     * @return an integer within the specified range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + low + " - " + high + "] : ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the new line from the buffer
                if (retVal < low || retVal > high) {
                    System.out.println("Your input is out of range. Please try again.");
                } else {
                    done = true;
                }
            } else // Not a number
            {
                trash = pipe.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        return retVal;
    }

    /**
     * Get a yes/no confirmation from the user
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter
     * @return true for Y, false for N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter Y or N. Please try again.");
            }
        } while (!done);

        return retVal;
    }

    /**
     * Get a string that matches a regular expression
     *
     * @param pipe   Scanner to use for input
     * @param prompt prompt to display to the user to indicate what to enter and the Regex
     * @param regEx  regular expression the input must match
     * @return A string that matches the provided regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + regEx + "] : ");
            retString = pipe.nextLine();
            if (retString.matches(regEx)) {
                done = true;
            } else {
                System.out.println("Your input does not match the required format: " + regEx + ". Please try again.");
            }

        } while (!done);

        return retString;
    }


    public static void prettyHeader(String msg) {
        final int WIDTH = 60;

        // Top border
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Middle line: 3 stars on each side, message centered in remaining space
        String sideStars = "***";
        int innerWidth = WIDTH - (sideStars.length() * 2); // 60 - 6 = 54
        int paddingTotal = innerWidth - msg.length();
        int leftPadding = paddingTotal / 2;
        int rightPadding = paddingTotal - leftPadding;

        // Print middle line
        System.out.print(sideStars); // left stars
        for (int i = 0; i < leftPadding; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++) {
            System.out.print(" ");
        }
        System.out.print(sideStars); // right stars
        System.out.println();

        // Bottom border
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}