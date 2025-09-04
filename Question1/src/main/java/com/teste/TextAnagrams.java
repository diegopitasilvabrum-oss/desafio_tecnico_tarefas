package com.teste;

import java.util.*;

public final class TextAnagrams {

    private TextAnagrams() {
    }

    /**
     * Generates all anagrams for a group of distinct letters for test developer
     * 
     * @param letters String of distinct letters (case-sensitive; 'A' != 'a')
     * @return list of all permutations
     * @throws IllegalArgumentException if invalid input
     */
    public static List<String> generate(String letters) {
        validation(letters);
        char[] arr = letters.toCharArray();
        boolean[] used = new boolean[arr.length];
        StringBuilder path = new StringBuilder(arr.length);
        List<String> result = new ArrayList<>();

        backtrack(arr, used, path, result);
        return result;
    }

    private static void backtrack(char[] arr, boolean[] used, StringBuilder path, List<String> out) {

        if (path.length() == arr.length) {
            out.add(path.toString());
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (used[i])
                continue;
            used[i] = true;
            path.append(arr[i]);
            backtrack(arr, used, path, out);
            path.deleteCharAt(path.length() - 1);
            used[i] = false;
        }
    }

    private static void validation(String letters) {
        if (letters == null || letters.isBlank()) {
            throw new IllegalArgumentException("Entrada não pode ser vazia");
        }
        for (char c : letters.toCharArray()) {
            if (!Character.isLetter(c)) {
                throw new IllegalArgumentException("Entrada deve conter somente letras.");
            }
        }
        Set<Character> seen = new HashSet<>();
        for (char c : letters.toCharArray()) {
            if (!seen.add(c)) {
                throw new IllegalArgumentException("Entrada deve conter diferentes letras.");
            }
        }
    }

    /** CLI entry point for test please check documentation */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Entrada vazia no sistema por favor utilize o argos de entrada.");
            return;
        }
        List<String> anagrams = generate(args[0]);
        anagrams.forEach(System.out::println);
    }
}
