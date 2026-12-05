
// import java.util.HashMap;

class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> sLetter = new HashMap<>();
        HashMap<Character, Integer> tLetter = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            sLetter.put(s.charAt(i), sLetter.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            tLetter.put(t.charAt(i), tLetter.getOrDefault(t.charAt(i), 0) + 1);
        }

        return sLetter.equals(tLetter);
    }
}
