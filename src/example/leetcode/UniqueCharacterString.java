package example.leetcode;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class UniqueCharacterString {
            // Create a method which returns:
            // true - if there are unique only characters in String
            // false - if not
            // eg: Lukasz - true
            // eg: hello - false (there are two 'l')
            // ignore case
    /*public static boolean isUnique(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        str = str.toLowerCase();
        boolean[] charSet = new boolean[26];
        for (int i = 0; i < str.length(); i++) {
            int index = str.charAt(i) - 'a';
            if (charSet[index]) {
                return false;
            }
            charSet[index] = true;
        }
        return true;
    }*/

    public static boolean isUnique(String input) {
        String lowercased = input.toLowerCase();

        Set<Character> helpingSet = new HashSet<>();

        for (Character character : lowercased.toCharArray()) {
            if (!helpingSet.add(character)) {
                return false;
            }
        }

        return true;
    }

    // Create a method which returns first unique character from String. Ignore case. Return any other character like '?' if there's no unique characters
    // eg: hello - returns 'h' as the 'h' is first and not repeating
    // eg: aaaaaaaabdbbbbbbciiiiii - returns 'd'. There are two unique letters: 'd' and 'c' but 'd' is before 'c'
    // eg: aaaabbbbcccc - returns '?'. No unique characters

    /*public static char firstUniqueCharacter(String str) {
        if (str == null || str.length() == 0) {
            return '?';
        }
        str = str.toLowerCase();
        int[] charCount = new int[26];
        for (int i = 0; i < str.length(); i++) {
            charCount[str.charAt(i) - 'a']++;
        }
        for (int i = 0; i < str.length(); i++) {
            if (charCount[str.charAt(i) - 'a'] == 1) {
                return str.charAt(i);
            }
        }
        return '?';
    }*/

    public static Character firstUniqueCharacter(String input) {
        String lowercased = input.toLowerCase();

        Map<Character, Integer> frequencyMap = new LinkedHashMap<>();

        for (Character character : lowercased.toCharArray()) {
            Integer currentCharFrequency = frequencyMap.getOrDefault(character, 0);
            frequencyMap.put(character, currentCharFrequency + 1);
        }

        return frequencyMap
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('?');
    }



    public static void main(String[] args) {
        System.out.println(isUnique("Lukasz")); // true
        System.out.println(isUnique("hello")); // false
        System.out.println(isUnique("")); // false
        System.out.println(isUnique(null)); // false
        System.out.println(isUnique("abcdefg")); // true

        System.out.println(firstUniqueCharacter("hello")); // h
        System.out.println(firstUniqueCharacter("aaaaaaabdbbbbbbciiiiii")); // d
        System.out.println(firstUniqueCharacter("aaaabbbbcccc")); // ?
        System.out.println(firstUniqueCharacter("")); // ?
        System.out.println(firstUniqueCharacter(null)); // ?
        System.out.println(firstUniqueCharacter("Lukasz")); // L
        System.out.println(firstUniqueCharacter("LukaszLukasz")); // ?
        System.out.println(firstUniqueCharacter("LukaszLukaszL")); // L
        System.out.println(firstUniqueCharacter("LukaszLukaszLukasz")); // ?
        System.out.println(firstUniqueCharacter("LukaszLukaszLukaszL")); // L
        System.out.println(firstUniqueCharacter("LukaszLukaszLukaszLu")); // L


    }

}
