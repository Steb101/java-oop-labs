package labs.lab2;
import java.util.regex.Pattern;
import java.util.Collections;
import java.util.regex.Matcher;


public class Main {
    /**
     * check if value is an odd number
     * 1,3,5,7,9, 11 etc are odd numbers
     * 0 <= value <= 100000
     * @param value
     * @return true if it is an odd number
     */
    public static boolean isOdd(int value) {
        return value % 2 != 0;
    }
    /**
     * A year with 366 days is called a leap year.
     * Leap years are necessary to keep the calendar synchronized with the sun
     * because the earth revolves around the sun once every 365.25 days.
     * Usually years that are divisible by 4 are leap years, for example 1996.
     * Actually, that figure is not entirely precise, and for all dates after 1582
     the following Gregorian correction applies:
     * Every year divisible by 4 is a leap year, except years evenly divisible by
     100 (for example, 1900),
     * which are not leap years unless evenly divisible by 400 (for example, 2000).
     * Implement a method isLeapYear that computes whether that year is a leap
     year.
     * 1000 <= value <= 3000
     * @param value
     * @return true if it is a leap year
     */
    public static boolean isLeapYear(int value) {

        return (value % 4 == 0 && !(value % 100 == 0)) || (value % 400 == 0);
    }
    /**
     * Given two integer values greater than 0, return whichever value is nearest
     to 22 without going over.
     * If they both go over, return 0.
     */
    public static int getNearest22(int a, int b) {

        if (a > 22 && b > 22) return 0;
        else if (a > 22) return b;
        else if (b > 22) return a;
        else return Math.max(a, b);
    }
    /**
     * check if the provided string is a valid format of password
     *
     * A valid password should:
     * at least has 8 characters; at most has 16 characters
     * should only contain a-z A-Z 0-9, no special characters are allowed
     * should contain at least a lower case, an upper case and a numeric digit.
     *
     * @return true if it is valid
     */
    public static boolean isValidPassWord(String password) {
        return password.matches("(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])[a-zA-Z0-9]{8,16}");
    }
    /**
     * computes the solution for a quadratic equation,
     * given coefficients a, b, and c from the equation ax^2 + bx + c = 0.
     * a is never 0.
     * hint: there is a formula to solve quadratic equations
     *
     * @return an Array with two candidate REAL roots(they can be the same); If
    there are no REAL ROOTS, return null;
     */
    public static double[] solveQuadratic (double a, double b, double c) {
        double bSquared = Math.pow(b, 2);
        double fourAC = 4.0 * a * c;
        double d = bSquared - fourAC;

        if (d < 0) {
            return null;
        } else {
            double inverseCommonFactor = 1 / (2.0 * a);
            double sqrtDiscriminant = Math.sqrt(d);
            double negatedB = -1 * b;
            double sumForRoot1 = negatedB + sqrtDiscriminant;
            double root1 = sumForRoot1 * inverseCommonFactor;
            double differenceForRoot2 = negatedB - sqrtDiscriminant;
            double root2 = differenceForRoot2 * inverseCommonFactor;
            double[] resultRoots = new double[]{root1, root2};
            return resultRoots;
        }
    }
    /**
     * return a string that can print out "love you" for a given number of lines
     * input is an integer and it >= 1
     * First line has only one "love you", the subsequent lines have two more "love
     you" than last line.
     * Multiple "love you" are separated by ", "
     *
     * example:
     * Input: 5
     * Output: a string that can be printed to be:
     * love you
     * love you, love you, love you
     * love you, love you, love you, love you, love you
     * love you, love you, love you, love you, love you, love you, love you
     * love you, love you, love you, love you, love you, love you, love you, love
     you, love you
     *
     * @param num the number of lines to be printed
     * @return string that correspond to a pyramid of
     */
    public static String getLoveYouString(int num) {
        StringBuilder output = new StringBuilder();
        for (int i = 1; i <= num; i++) {
            String currentLine = String.join(", ", Collections.nCopies((i * 2) - 1, "love you"));
            output.append(currentLine);
            if (i < num) output.append("\n");
        }
        return output.toString();
    }
    /**
     * Write a method that accepts a String as a parameter,
     * and returns the max value of the numbers appearing in the string,
     * ignoring all other characters.
     * A "number" in this case is a series of 1 or more digit chars in a row.
     * all candidate numbers are positive and can be represented in "int" type
     variable
     * If there is no numbers in the string, return 0
     *
     * Note: Character.isDigit(char) tests if a char is one of the chars '0', '1',
     .. '9'. Integer.parseInt(string) converts a string to an int.
     *
     * @param string input
     * @return max of values
     */
    public static int getMaxFromString(String string) {
        Pattern patternForDigits = Pattern.compile("\\d+");
        Matcher matcherForDigits = patternForDigits.matcher(string);

        int num = 0;
        while (matcherForDigits.find()) {
            String matchedSubstring = matcherForDigits.group();
            int numFromMatchedSubstring = Integer.parseInt(matchedSubstring);
            if (numFromMatchedSubstring > num) {
                num = numFromMatchedSubstring;
            }
        }
        return num;
    }
}
