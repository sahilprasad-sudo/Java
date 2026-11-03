package ArraysAndMatrices;

public class maximumSubarray {
    public static void main(String[] args) {
    int sum = 0;
    int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    int max = Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
            if(sum<0){
                sum = 0;
            }
            sum+=arr[i];
            max=Math.max(max,sum);
        }
        System.out.println(max);
    }
    
}
