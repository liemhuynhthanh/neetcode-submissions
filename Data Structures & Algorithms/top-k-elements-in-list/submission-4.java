class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap();
        for(int i=0;i<nums.length;i++){
                // map.put(nums[i],map.getOrDefault(map.get(nums[i]),0)+1);
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        // nums[0]=1 - 1:1  nums[1]=2  -  2:1 -- nums [3]=2 - 2:2 ...
        //  key value
        //  1    1
        //  2    2
        //  3    3

        List<Integer> [] bucket= new List[nums.length+1];
        for (int num : map.keySet()) {
              int freq = map.get(num);

            if(bucket[freq]==null){
                bucket[freq]=new ArrayList();
            }
            bucket[freq].add(num);

        }
        // 0 freq=0 -- null -- bucket[0]=[]
        // 1 freq=1 -- null -- bucket[1]=[1]
        // 2 freq=2 -- null -- bucket [2]=[2]
        // 3 freq=3 -- null -- bucket[3]=[3]
        int [] result = new int[k];
        int index=0;
        //
        for (int i = bucket.length - 1; i >= 0 && index < k; i--){
            if (bucket[i] != null) {
        for (int num : bucket[i]) {
            result[index++] = num;

            if (index == k) break;
        }
    }
        }
    return result;
    }
}
