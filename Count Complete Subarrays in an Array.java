class Solution {
    public int countCompleteSubarrays(int[] nums) {


        int k=(int) Arrays.stream(nums).distinct().count();

        int count=0;
        int n=nums.length;

       
       for(int i=0;i<n;i++){
         Map<Integer,Integer> seen=new HashMap<>();
            for(int j=i;j<n;j++){
                seen.put(nums[j],seen.getOrDefault(nums[j],0)+1);

                if(seen.size()==k){
                    count++;
                }
         }
    }


return count;

   
        


        
    }
}
