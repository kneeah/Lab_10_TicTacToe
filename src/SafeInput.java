import java.util.Scanner;

public class SafeInput {

    /**
     * Gets a non-zero-length string from the user.
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an integer value entered by the user
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retValue = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("You must enter a valid integer!");
            }
            pipe.nextLine();
        } while (!valid);

        return retValue;
    }

    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a double value entered by the user
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retValue = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("You must enter a valid number!");
            }
            pipe.nextLine();
        } while (!valid);

        return retValue;
    }

    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low    low end of the inclusive range
     * @param high   high end of the inclusive range
     * @return an integer value within the specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retValue = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                if (retValue >= low && retValue <= high) {
                    valid = true;
                } else {
                    System.out.println("Number is out of range! Try again.");
                }
            } else {
                System.out.println("You must enter a valid number!");
            }
            pipe.nextLine();
        } while (!valid);

        return retValue;
    }

    /**
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low    low end of the inclusive range
     * @param high   high end of the inclusive range
     * @return a double value within the specified range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retValue = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                if (retValue >= low && retValue <= high) {
                    valid = true;
                } else {
                    System.out.println("Number is out of range! Try again.");
                }
            } else {
                System.out.println("You must enter a valid number!");
            }
            pipe.nextLine();
        } while (!valid);

        return retValue;
    }

    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return true if the user enters Y or y, false if N or n
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response;
        boolean valid = false;
        boolean result = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();

            if (response.equalsIgnoreCase("Y")) {
                valid = true;
                result = true;
            } else if (response.equalsIgnoreCase("N")) {
                valid = true;
                result = false;
            } else {
                System.out.println("You must enter Y or N. Try again.");
            }
        } while (!valid);

        return result;
    }

    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param regEx the regex pattern to match
     * @return a string that matches the regex pattern
     */

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retVal = "";
        boolean valid = false;

        do {
            System.out.print("\n" + prompt + ": ");
            retVal = pipe.nextLine();

            if(retVal.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("Error: Invalid format. Please match the required pattern.");
            }
        } while(!valid);

        return retVal;
    }
    /**
     * @param msg the message to display in the header
     */
    public static void prettyHeader(String msg) {
        int totalWidth = 60;
        int stars = 3;

        for(int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();

        int availableSpace = totalWidth - (stars * 2);
        int spacesNeeded = availableSpace - msg.length();
        int spacesBefore = spacesNeeded / 2;
        int spacesAfter = spacesNeeded - spacesBefore;

        for(int i = 0; i < stars; i++) {
            System.out.print("*");
        }
        for(int i = 0; i < spacesBefore; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for(int i = 0; i < spacesAfter; i++) {
            System.out.print(" ");
        }
        for(int i = 0; i < stars; i++) {
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}