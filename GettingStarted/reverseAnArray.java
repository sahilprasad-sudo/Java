package GettingStarted;

public class reverseAnArray {
    public static void main(String[]args){
        int arr[] = {1, 2, 3, 4, 5};
        for(int i=arr.length;i>arr.length/2;i--){
            int temp = arr[i];
            arr[i] = arr[arr.length-i];
            arr[arr.length-i] = temp;
        }
        System.out.println(arr);
    }
}
