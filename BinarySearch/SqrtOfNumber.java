public class SqrtOfNumber {
    static int sqrt(int n){
        if(n==1){
            return 1;
        }
        int low=1,high=n;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if((mid*mid)<=n){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int n=36;
        System.out.println(sqrt(n));
    }
}
