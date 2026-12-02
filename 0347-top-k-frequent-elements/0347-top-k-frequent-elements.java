class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        List<Integer>[] arr = new ArrayList[n+1];
        for(int i=0;i<=n;i++){
            arr[i]=new ArrayList<>();
        }

        Map<Integer,Integer> fq = new HashMap<>();
        for(int i=0;i<n;i++){
            fq.put(nums[i],fq.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> entry: fq.entrySet())
        {
            int val = entry.getKey(); int freq = entry.getValue();
            arr[freq].add(val);
        }

        int[] ans = new int[k]; int idx=0;
        for(int i=n;i>=0;i--)
        {
            if(!arr[i].isEmpty()){
                for(int j=0;j<arr[i].size();j++)
                {
                    ans[idx]=arr[i].get(j); idx++;
                    if(idx==k) return ans;
                }
            }
        }
        return ans;
    }
}