package example.leetcode;

public class NonRepeatCharacter {
    /*
    Implement a function to find the first non-repeating character in a string
    Problem Statement: Write a function that takes a string as input and returns the first character
    that does not repeat anywhere in the string. If all characters repeat, return a placeholder (e.g., '_’).

    Signature:
    public static char firstNonRepeatingChar(String s)
    Example:
    Input: "swiss"
    Output: 'w'  // 's' repeats, 'w' does not
     */

    public static char firstNonRepeatingChar(String s) {
        int[] charCount = new int[256]; // Assuming ASCII characters
        for (char c : s.toCharArray()) {
            charCount[c]++;
        }
        for (char c : s.toCharArray()) {
            if (charCount[c] == 1) {
                return c;
            }
        }
        return '_'; // Placeholder if all characters repeat
    }

    public static void main(String[] args) {
        String input = "swiss";
        char result = firstNonRepeatingChar(input);
        System.out.println("The first non-repeating character is: " + result);
    }
}
