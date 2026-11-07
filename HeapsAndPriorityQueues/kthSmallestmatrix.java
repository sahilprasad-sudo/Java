package HeapsAndPriorityQueues;
import java.util.*;

public class kthSmallestmatrix {
    public static void main(String args[]){
        //entries are {value,row,col}

    }
    public int kthSmallest(int [][]m,int k){
        int n = m.length;
        var pq = new PriorityQueue<int[]>((a,b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1],b[1]));

        for(int r=0;r<n;r++){
            pq.offer(new int[]{m[r][0],r,0});
        }
        for(int i=0;i<k-1;i++){
            int[] top = pq.poll();
            int r = top[1];
            int c = top[2];
            if(c+1 < m[r].length){
                pq.offer(new int[]{m[r][c+1],r,c+1});
            }
        }
        return pq.peek()[0];
    }
}
