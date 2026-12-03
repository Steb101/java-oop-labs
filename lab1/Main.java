package labs.lab1;

import java.awt.Point;
import java.awt.geom.Line2D;
import java.util.Random;
public class Main {
    /**
     * Given a string, remove all 's' 'a' 'd' to make it happy
     *
     * @param str the input string
     * @return the string with all occurrences of 's' 'a' 'd' removed
     */
    public static String problem1_remove_sad(String str) {
        return str.replaceAll("[sad]", "");
    }
    /**
     * I like 'x'. Given a string, if one or both of the first 2 chars is 'x',
     return the string
     * unchanged; otherwise return the string with removing the first two
     characters. The string
     * may be any length, including 0.
     *
     * @param str the input string
     *
     * @return the string with the r's removed, according to the rules
     */
    public static String problem2_like_x(String str) {
        if (str.length() == 0) {
            return "";
        }
        if (str.length() >= 2) {
            if (str.charAt(0) == 'x' || str.charAt(1) == 'x') {
                return str;
            } else {
                return str.substring(2);
            }
        }
        return str;
    }
    /**
     * This method will pick a combination of numbers in a lottery. In this
     lottery,
     * players can choose 6 numbers (possibly repeated) between 1 and 20 (both
     inclusive).
     * Construct an object of the Random class (see the Java API docs) and invoke
     an
     * appropriate method to generate each number. Your method should return a
     String that
     * contains this sentence: "The winning numbers are ", followed by the 6
     numbers with
     * one space in between each number.
     *
     * @return "The winning numbers are ", followed by 6 randomly-generated
    numbers
     * with one space in between each number.
     */
    public static String problem3_drawNumbers() {
        Random random = new Random();
        StringBuilder result = new StringBuilder("The winning numbers are ");
        for (int i = 0; i < 6; i++) {
            int number = random.nextInt(20) + 1;
            result.append(number).append(" ");
        }
        return result.toString();
    }
    /**
     * Given a string and an integer, return a new string with the following
     transformations
     * applied:
     * 1. Reverse the characters in the string
     * 2. Insert the integer after the first character in the string
     *
     * The string will always have length of at least 1, and the integer will
     always be a valid integer.
     *
     * Hint: See the StringBuilder class in the Java API docs.
     *
     * @param str the input string
     * @param num the integer to insert
     *
     * @return the string reversed, with the number inserted after the first
    character in the string
     */
    public static String problem4_reverseAndInsert(String str, int num) {
        StringBuilder reversedStr = new StringBuilder(str).reverse();
        reversedStr.insert(1, num);
        return reversedStr.toString();
    }
    /**
     * This method will calculate and return the distance from the line segment
     joining the points
     * (100, 100) and (200, 200) to the given Point.
     *
     * Hint: use the ptSegDist method of the Line2D class.
     *
     * @param p the point from which to calculate the distance to the line
    segement
     *
     * @return the distance from the given point to the line segment joining the
    points
     * (100, 100) and (200, 200)
     */
    public static double problem5_getLineDistance(Point p) {
        Line2D line = new Line2D.Double(100, 100, 200, 200);
        return line.ptSegDist(p);
    }
}