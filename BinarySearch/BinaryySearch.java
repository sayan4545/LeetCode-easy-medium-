package BinarySearch;
import java.util.*;

public class BinaryySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the target : ");
        int target = sc.nextInt();
        int[] arr = new int[]{1,2,3,4,5,6};
        int[][] arr2D = new int[][]{ {1, 2, 3}, {4, 5, 6}, {9, 10, 11} };
        // System.out.println(BinarySearch(arr, target)); 
        // System.out.println(LinearSearch(arr,target)); 
        //System.out.println(SearchIn2DArray(arr2D, target));
        sc.close();
    }
   
    public static int BinarySearch(int[] arr, int target){
        int l = 0;
        int h = arr.length-1;
        int ans = -1;
        while (l<=h) {
            int m = l +(h-l)/2;
            if(arr[m]==target) return m;
            if(arr[m]>target){
                h = m-1;
            }else{
                l = m+1;
            }
        }
        return ans;
    }
    public static int LinearSearch(int[] arr , int target){
        for(int i =0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static Boolean SearchIn2DArray(int[][] arr, int target){
        /*
            1,3,5
            6,8,9
            11,13,17
    
        */


        int m = arr.length;
        int n = arr[0].length;
        int start = 0;
        int end = m*n-1;
        while(start<=end){
            int mid = start +(end-start)/2;
            int row = mid/n;
            int col = mid%n;
            if(arr[row][col]==target) return true;
            else if(arr[row][col]>target){
                end = mid -1;
            }
            else{
                start = mid +1;
            }
        }
        return false;
    }

    
    
}