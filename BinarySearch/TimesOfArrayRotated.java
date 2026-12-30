package BinarySearch;

public class TimesOfArrayRotated {
    static int min(int arr[]){
        int low=0;
        int high=arr.length-1;
        int ans=0;
        if(arr.length==1){
            return 0;
        }
        if(arr[low]<=arr[high]){
            return 0;
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
               if(arr[ans]>arr[low]){
                ans=low;
               }
               low=mid+1;
            }else{
                if(arr[ans]>arr[mid]){
                    ans=mid;
                }
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={7,8,9,10,11,1,2,3,4,5,6};
        System.out.println(min(arr));
    }
}
