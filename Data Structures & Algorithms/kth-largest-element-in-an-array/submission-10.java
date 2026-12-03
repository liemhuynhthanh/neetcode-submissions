class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> qp= new PriorityQueue();
        
        for (int num: nums){
            qp.offer(num);
            if(qp.size()>k){
            qp.poll();
        }
        }
        return qp.peek();
        
    }
}
