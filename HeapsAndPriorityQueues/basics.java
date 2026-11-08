package HeapsAndPriorityQueues;
import java.util.*;

class basics{
    public static void main(String args[]){
        PriorityQueue<Integer>pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.offer(10);
        pq.offer(20);
        pq.offer(80);
        pq.offer(90);
        pq.offer(12);
        pq.offer(0);
        System.out.println(pq);
        //it arranges on the basis of that the children be smaller than the parent
        System.out.println();

    }
}