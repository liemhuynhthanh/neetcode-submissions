class Solution {
    public int[] countBits(int n) {
        int [] result= new int [n+1];
        result[0]=0;
        if(n==0){
            return result;
        }
        for(int i=0;i<=n;i++){
            if(i%2!=0){
                result[i]=result[i/2]+1;
            }
            else{
                result[i]=result[i/2];
            }
        }
        return result;
    }
}

// n=4
// i=0 
// result[0]=result[1/2]=0
// i=1
// result[1]=result[0]+1 =1
//i=2
//  result[2]=result[1]=1
//i=3
// result[3]=result[3/2]+1=1+1=2
//i=4
//result[4]=resule[2]=1