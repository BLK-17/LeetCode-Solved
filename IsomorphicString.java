
class Solution {
    public boolean isIsomorphic(String s, String t) {
      //Half of the logic i've taken a yt(technosage) video as ref !
        // STEP 1: Create a HashMap to store character mappings.
        // Key = character from s, Value = corresponding character from t.
        Map<Character, Character> map = new HashMap<>();

        // STEP 2: Check whether both strings have equal lengths.
        // If lengths are different, return false.
        if (s.length() != t.length()) {
            return false;
        }

        // STEP 3: Traverse both strings using the same index.
        for (int i = 0; i < s.length(); i++) {

            // STEP 4: Check whether the current character of s
            // is already present as a key in the HashMap.
            if (map.containsKey(s.charAt(i))) {

                // STEP 5: If the character is already mapped,
                // retrieve its existing mapped character.
                // Compare it with the current character of t.
                // If they don't match, return false.
                if (!map.get(s.charAt(i)).equals(t.charAt(i))) {
                    return false;
                }

            } else {

                // STEP 6: If the current character of s is not mapped,
                // check whether the current character of t
                // is already present as a value in the HashMap.
                // If yes, another character is already using it.
                // Therefore, return false.
                if (map.containsValue(t.charAt(i))) {
                    return false;
                }

                // STEP 7: If both mapping conditions are satisfied,
                // insert the new character mapping into the HashMap.
                map.put(s.charAt(i), t.charAt(i));
            }
        }

        // STEP 8: If the loop completes without finding an invalid
        // mapping, both strings are isomorphic. Return true.
        return true;
    }
}
