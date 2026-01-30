package Patterns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {2,5,3,2};
        int low=0;
        int high= arr.length-1;
        mergesort(arr,low,high);
        System.out.println(Arrays.toString(arr));
    }

    public static void mergesort(int[] arr, int low, int high) {
        if(low >=high) return;
        int mid=(low+high)/2;
        mergesort(arr,low,mid);
        mergesort(arr,mid+1,high);
        merging(arr,low,mid,high);

    }

    public static void merging(int[] arr, int low, int mid, int high) {
        int left=low;
        int right=mid+1;
        List<Integer> temp = new ArrayList<Integer>();
        while(left<=mid && right <= high){
            if(arr[left] <=arr[right]){
                temp.add(arr[left++]);
            }
            else{
                temp.add(arr[right++]);
            }
        }

        while(left<=mid){
            temp.add(arr[left++]);
        }
        while(right<=high){
            temp.add(arr[right++]);
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp.get(i-low);
        }
    }
}
