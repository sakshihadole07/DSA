class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();

        //count frequency oof each
        for(String str:arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        //find kth element
        for(String str:arr){
            if(map.get(str)==1){
                k--;

                if(k==0){
                    return str;
                }
            }
        }
        return "";
    }
}