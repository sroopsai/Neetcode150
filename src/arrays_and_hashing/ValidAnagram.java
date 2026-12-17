package arrays_and_hashing;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    /**
     * Determines whether {@code t} is an anagram of {@code s}.
     *
     * @param s first input string
     * @param t second input string
     * @return {@code true} if {@code s} and {@code t} are anagrams, {@code false} otherwise
     */
    public boolean isAnagram(String s, String t) {
        // TODO: Implement solution
        if (s.length() != t.length()) return false;
//        char[] sSort = s.toCharArray();
//        char[] tSort = t.toCharArray();
//        Arrays.sort(sSort);
//        Arrays.sort(tSort);
//        System.out.println(Arrays.equals(sSort, tSort));

//        Map<Character, Integer> sMap = new HashMap<>();
//        Map<Character, Integer> tMap = new HashMap<>();
//        for(int i = 0; i < s.length(); i++) {
//            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
//            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
//        }
//
//        sMap.equals(tMap);

        int[] alphabetsFreq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            alphabetsFreq[s.charAt(i) - 'a']++;
            alphabetsFreq[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (alphabetsFreq[i] != 0) return false;
        }

        return true;

      //  throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter s: ");
        String s = parseString(reader.readLine());
        System.out.print("Enter t: ");
        String t = parseString(reader.readLine());

        ValidAnagram solver = new ValidAnagram();
        System.out.println(solver.isAnagram(s, t));
    }

    private static String parseString(String line) {
        if (line == null) {
            return "";
        }
        String trimmed = line.trim();
        if (trimmed.length() >= 2 && trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            return trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
}
