package HeapsAndPriorityQueues;
import java.util.*;

public class kthLargestElement {
    public static void main(String args[]){
        int arr[] = {1,2,8,4,5,7,10,0};
        element(arr, 3);
    }
    static void element(int arr[],int k){
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(int i=0;i<arr.length;i++){
            q.offer(arr[i]);
            if(q.size()>k){
                q.poll();
            } 
        }
        System.out.println(q.poll());
    }
}
