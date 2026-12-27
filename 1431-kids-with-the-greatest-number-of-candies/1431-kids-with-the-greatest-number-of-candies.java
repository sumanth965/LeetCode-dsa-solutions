class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> res= new ArrayList<>();
        // boolean[] res= new boolean[candies.length];
        for(int i=0;i<candies.length;i++){
           int sum= candies[i]+extraCandies;
           boolean val=true;
           for(int j=0;j<candies.length;j++){
                if(sum<candies[j]){
                    val=false;
                }
              
           }
           res.add(val);
        }return res;
    }
}