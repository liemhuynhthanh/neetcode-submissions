class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap=new HashMap();
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num, 0)+1);
        }
        
          PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> freqMap.get(b) - freqMap.get(a)
        );
        pq.addAll(freqMap.keySet());
        int [] res= new int[k];
        for(int i=0;i<k;i++){
            res[i]=pq.poll();
        }
       
        return res;
    }
}
