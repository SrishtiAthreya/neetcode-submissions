class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;

        Map<Character, Integer> h = new HashMap<>();

        for(int i=0;i<s.length();i++) {
            h.put(s.charAt(i),h.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++) {
            if(!h.containsKey(t.charAt(i))) {
                return false;
            } 

            int updatedVal= h.get(t.charAt(i))-1;
            if(updatedVal==0) {
                h.remove(t.charAt(i));
            } else {
                h.put(t.charAt(i),updatedVal);
            }
        }
        return h.isEmpty();
    }
}
