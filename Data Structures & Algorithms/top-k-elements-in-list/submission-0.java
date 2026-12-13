class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> h = new HashMap<>();
        for(int i: nums) {
            h.put(i,h.getOrDefault(i,0)+1);
        }
        List<Integer>[] bucket = new List[nums.length+1];
        for(int i: h.keySet()) {
            int freq = h.get(i);
            if(bucket[freq]==null) {
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(i);
        }
        int index=0;
        int[] result = new int[k];
        for(int i=bucket.length-1;i>=0 && index<k;i--) {
            if(bucket[i]!=null) {
                for(int j: bucket[i]) {
                    result[index++]=j;
                    if(index==k) return result;
                }
            }
        }
        return result;
    }
}
