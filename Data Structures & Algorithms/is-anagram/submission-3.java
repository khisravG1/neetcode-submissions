class Solution {
    public boolean isAnagram(String s, String t) {
        if ((s.length()) != (t.length()))
        {
            return false;
        }

        HashMap<Character, Integer> sLetters = new HashMap<>();
        HashMap<Character, Integer> tLetters = new HashMap<>();

        for (int i = 0; i < s.length(); i++)
        {
            sLetters.put(s.charAt(i),sLetters.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (int i = 0; i < s.length(); i++)
        {
            tLetters.put(t.charAt(i),tLetters.getOrDefault(t.charAt(i), 0) + 1);
        }


        return sLetters.equals(tLetters);
    }
}
