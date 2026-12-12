class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> h = new HashMap<>();

        for(String s: strs) {
            char[] a = s.toCharArray();
            Arrays.sort(a);
            String back = new String(a);
            if(!h.containsKey(back)) {
                h.put(back, new ArrayList<>());
            }
            h.get(back).add(s);
        }

    return new ArrayList<>(h.values());
    }
}
