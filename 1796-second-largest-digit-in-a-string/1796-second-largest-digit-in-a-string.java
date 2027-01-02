class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                set.add(ch -'0');
            }
        }
        int largest=-1;
        int secondLargest=-1;

        for(int digit:set){
            if(digit>largest){
                secondLargest=largest;
                largest=digit;
            }
        }
        return secondLargest;
    }
}