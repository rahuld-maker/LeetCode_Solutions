class Solution { 
    public int getnext(int n){
        int sum=0;

        while(n>0){
            int dight=n%10;
            sum=sum+dight*dight;
            n=n/10;

        }
        return sum;
    }
    public boolean isHappy(int n) {
        int slow=n;
        int fast=n;

        while(true){
            slow=getnext(slow);
            fast=getnext(getnext(fast));

            if(slow==1 || fast==1){
                return true;
            }
            if(slow==fast){
                return false;
            }
        }
    }
}