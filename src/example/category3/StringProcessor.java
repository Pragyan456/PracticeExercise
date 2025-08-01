package example.category3;

import java.util.HashMap;
import java.util.Map;

public class StringProcessor {
    /*
        Write a Java method that takes a string of text as input and returns a Map<String, Integer>
         (or e.g. Map<String, Long>) )containing each word and its number of occurrences.

        * The words should be case-insensitive ("I" and "i" are the same).
        * Punctuation (e.g., commas, periods) should be ignored.
        * Words should be split by whitespace.

        Example:
        Input: "I am a master, I am a winner"
        Output: {i=2, am=2, a=2, master=1, winner=1}
     */


    public static Map<String, Long> countWords(String text) {
        // Normalize the text to lowercase and remove punctuation
        String normalizedText = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "");

        // Split the text into words
        String[] words = normalizedText.split("\\s+");

        // Create a map to store word counts
        Map<String, Long> wordCountMap = new HashMap<>();

        // Count occurrences of each word
        for (String word : words) {
            if (!word.isEmpty()) {
                wordCountMap.put(word, wordCountMap.getOrDefault(word, 0L) + 1);
            }
        }

        return wordCountMap;
    }

    public static void main(String[] args) {
        String text = "I am a master, I am a winner";

        String text2 = "I am a master,              I am a winner";

        // Call the countWords method and store the result
        Map<String, Long> wordCounts = countWords(text);

        // Print the word counts
        System.out.println("Word Counts: " + wordCounts);

        Map<String, Long> wordCounts2 = countWords(text);
        System.out.println("Word Counts with space: " + wordCounts2);
    }




}
