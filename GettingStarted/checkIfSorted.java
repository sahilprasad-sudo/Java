package GettingStarted;

public class checkIfSorted {
    public static void main(String[] args){
        int []arr = {1, 2, 2, 5, 8};
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                System.out.println("Unsorted");
            }
        }
        System.out.println("Sorted");
    }
}
