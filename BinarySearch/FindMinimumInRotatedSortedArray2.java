package BinarySearch;

public class FindMinimumInRotatedSortedArray2 { // for duplicates elements

    static  int min(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int low=0,high=nums.length-1;
        int ans=Integer.MAX_VALUE;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[low]==nums[mid]){
                ans=Math.min(ans,nums[low]);
                low++;
                continue;
            }
            if(nums[high]==nums[mid]){
                ans=Math.min(ans,nums[high]);
                high--;
                continue;
            }
            if(nums[low]<=nums[mid]){
                ans=Math.min(ans,nums[low]);
                low=mid+1;
            }else{
                ans=Math.min(ans,nums[mid]);
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
         int arr[]={3,3,4,5,0,1,1,2,3,3};
        System.out.println(min(arr));
    }
}
