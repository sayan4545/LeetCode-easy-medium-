package BinarySearch;

public class SearchInARotatedArray {
    public static void main(String[] args) {
        
    }

    public static int searchInARotatedArray(int[] arr, int target){
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid = low +(high-low)/2;
            if(arr[mid]==target) return mid;
            if(arr[low]<=arr[mid]){
                //left sorted
                if(target>=arr[low] && target<arr[mid]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            else{
                if(target>arr[mid]&& target<=arr[high]){
                    low = mid +1;
                }
                else{
                    high = mid-1;
                }
            }
            // [4,5,6,1,2]
        }
        return -1;
    }
    
}
