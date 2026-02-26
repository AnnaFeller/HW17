

import java.util.*;


public class Anagramm {


    public static void main(String[] args) {
        String baseWord = "electricity";


        System.out.println(baseWord + " | " + "electric" + " -> " + isAnagram(baseWord, "electric"));
        System.out.println(baseWord + " | " + "city" + " -> " + isAnagram(baseWord, "city"));
        System.out.println(baseWord + " | " + "tet" + " -> " + isAnagram(baseWord, "tet"));
        System.out.println(baseWord + " | " + "let" + " -> " + isAnagram(baseWord, "let"));
        System.out.println(baseWord + " | " + "tree" + " -> " + isAnagram(baseWord, "tree"));
        System.out.println(baseWord + " | " + "critic" + " -> " + isAnagram(baseWord, "critic"));


        System.out.println(baseWord + " | " + "tot" + " -> " + isAnagram(baseWord, "tot"));
        System.out.println(baseWord + " | " + "tet " + " -> " + isAnagram(baseWord, "tet "));
        System.out.println(baseWord + " | " + "teeeet" + " -> " + isAnagram(baseWord, "teeeet"));
        System.out.println(baseWord + " | " + " toot" + " -> " + isAnagram(baseWord, " toot"));
        System.out.println(baseWord + " | " + "1tot" + " -> " + isAnagram(baseWord, "1tot"));
        System.out.println(isAnagram(baseWord, "electricityy"));


    }


    public static boolean isAnagram(String word, String anagram) {

        if (word == null || anagram == null)
            return false;
        word = word.trim();
        anagram = anagram.trim();

        Map<Character, Integer> letters = new HashMap<>();

        for (char c : word.toCharArray()) {
            letters.put(c, letters.getOrDefault(c, 0) + 1);
        }for (char c : anagram.toCharArray()) {
            if (!Character.isLetter(c))
                return false;
            if (!letters.containsKey(c))
                return false;
            int count = letters.get(c);
            if (count == 0)
                return false;
            letters.put(c, count - 1);
        }

        return true;
    }
}
