package BinarySearch;

import java.util.Scanner;

public class SearchInRotateSortedArray2 {
    public static boolean bsearch( int n,int a[],int key){
        int low=0;int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(a[mid]==key){
              return true;
            }else if(a[mid]==a[low] &&  a[mid]==a[high]){
                low=low+1;
                high=high-1;
                continue;
            }
            else if(a[low]<=a[mid]){
                if(key>=a[low] && key<=a[mid]){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else{
                if(key>=a[mid] && key<=a[high]){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //Binarysearch bs=new Binarysearch();
        System.out.println("enter the size of array : ");
        int n=5;
        int a[]={3,0,2,3,3,};
        int key=0;
        if(bsearch(n,a,key)){
            System.out.println("element found ");
        }
        else{
            System.out.println("element not   found");
        }
    }
}
