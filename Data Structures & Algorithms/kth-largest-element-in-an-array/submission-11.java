class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> qp= new PriorityQueue();
        
        for (int num: nums){
            qp.offer(num);
            if(qp.size()>k){
            qp.poll();
        }
        }
        int [] res=new int[k];
        int result;
        for(int i=0;i<k;i++){
            res[i]=qp.poll();
        }
        result=res[0];
        return result;
        
    }
}
