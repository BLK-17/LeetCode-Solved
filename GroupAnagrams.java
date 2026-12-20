class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String wrd : strs){
           // 1. Convert word into a character array
            char[] arr = wrd.toCharArray();
         // 2. Sort the character array
            Arrays.sort(arr);
          // 3. Create a sorted String (key)
            String key = new String(arr);
          // 4. If key doesn't exist, create an empty ArrayList
            map.putIfAbsent(key, new ArrayList());
          // 5. Add original word to the list associated with key
            map.get(key).add(wrd);
        }
        return new ArrayList<>(map.values());
    }
}
