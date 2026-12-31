package BinarySearch;

public class MinimunInRotatedSortedArray {//For Unique Elements
    static int min(int arr[]){
        int low=0;
        int high=arr.length-1;
        int ans=Integer.MAX_VALUE;
        if(arr.length==1){
            return arr[0];
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
                ans=Math.min(ans,arr[low]);
                low=mid+1;
            }else{
                ans=Math.min(ans,arr[mid]);
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={3,4,5,1,2};
        System.out.println(min(arr));
    }
}
