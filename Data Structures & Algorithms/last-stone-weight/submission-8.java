class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap= new PriorityQueue<>((a,b)-> b-a);
        
        for(int stone:stones){
            maxHeap.offer(stone);     
            
        }
        while(maxHeap.size()>1){
            
                int first=maxHeap.poll();
                int second=maxHeap.poll();
                int point=first-second;
                if(point> 0){
                    maxHeap.offer(point);
                }
        }
        return maxHeap.isEmpty()?0:maxHeap.peek();

    }
}
