class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            int[] count = new int[26];
            for(int i=0; i<str.length(); i++){
                count[str.charAt(i)-'a']++;
            }

            StringBuilder keyBuilder = new StringBuilder();
            for(int num: count){
                keyBuilder.append('#').append(num);
            }

            String key = keyBuilder.toString();

            map.computeIfAbsent(key, k->new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
