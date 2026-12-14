class Solution {
    public boolean isPalindrome(String s) {
      String word = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
      int left=0;
      int right = word.length()-1;
      while(left<right) {
        if(word.charAt(left)!=word.charAt(right)) {
            return false;
        } else {
            left++;
            right--;
        }
      }
      return true;  
    }
}
