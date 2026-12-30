package BinarySearch;

import java.util.Scanner;

public class SearchInRotateSortedArray {
    public static boolean bsearch( int n,int a[],int key){
        int low=0;int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(a[mid]==key){
              return true;
            }else if(a[low]<=a[mid]){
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
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter the elements to array : ");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("enter the key element to search : ");
        int key=sc.nextInt();
        if(bsearch(n,a,key)){
            System.out.println("element found ");
        }
        else{
            System.out.println("element not   found");
        }
    }
}
