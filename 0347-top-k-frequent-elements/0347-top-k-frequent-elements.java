class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> fq = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            fq.put(nums[i],fq.getOrDefault(nums[i],0)+1);
        }
        List<Map.Entry<Integer,Integer>> lst = new ArrayList<>(fq.entrySet());


        lst.sort((a,b) -> b.getValue().compareTo(a.getValue()));

        // for(int i=0;i<lst.size();i++){
        //     System.out.println(lst.get(i).getKey() + " " + lst.get(i).getValue());
        // }

        int[] ans = new int[k];
        for(int i=0;i<k;i++){
            ans[i]=lst.get(i).getKey();
        }
        return ans;
    }
}