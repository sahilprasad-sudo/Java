package HeapsAndPriorityQueues;
import java.util.*;

public class kthSmallestElement {
    public static void main(String args[]){
        int arr[]={1,2,3,5,0,10,4,8};
        element(arr, 4);
    }
    static void element(int arr[],int k){
        PriorityQueue<Integer>q=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            q.offer(arr[i]);
            if(q.size()>k){
                q.poll();
            }
        }
        System.out.println(q.peek());
    }
}
