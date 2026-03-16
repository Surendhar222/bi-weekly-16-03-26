import java.util.*;

public class KthLargestElement {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(3,2,3,1,2,4,5,5,6));
        int k = 4;

        Queue<Integer> queue = new PriorityQueue<>();

        for (int i : list){
            queue.offer(i);
        }

        for(int i = 0 ; i < list.size() - k ; i++){
            queue.poll();
        }

        System.out.println(queue.poll());
    }
}
