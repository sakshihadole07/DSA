class Solution {
    public String firstPalindrome(String[] words) {
        for(String word : words){
            int left=0;
            int right=word.length()-1;
            boolean isPalindrom=true;
            while(left<right){
                if(word.charAt(left)!=word.charAt(right)){
                    isPalindrom=false;
                    break;
                }
                left++;
                right--;
            }
            if(isPalindrom)
            return word;
        }
        return "";
    }
}