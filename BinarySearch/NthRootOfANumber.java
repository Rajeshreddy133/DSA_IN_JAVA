package BinarySearch;

public class NthRootOfANumber {

    static int nthRoot(int n,int root){
        int low=1;
        int high=n;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(Math.pow(mid,root)==n){
                ans=mid;
                break;
            }else if(Math.pow(mid,root)<n){
                ans=mid;
                low=mid+1;
            }else{
                ans=mid;
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int num=27;
        int root=4;
        System.out.println(nthRoot(num,root));
    }
}
