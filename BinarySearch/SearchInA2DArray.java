package BinarySearch;

public class SearchInA2DArray {
    public static void main(String[] args) {
        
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
