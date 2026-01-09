import java.util.LinkedList;
import java.util.Queue;

public class GenerateBinaryUsingQueue {
    
    public static void main(String[] args) {
        
        Queue<String> q = new LinkedList<>();
        int N = 5;
        q.add("1");

        for(int i=0; i<N; i++){

            String curr = q.poll();
            System.out.println(curr+" ");

            q.add(curr + "0");
            q.add(curr + "1");
        }
    }
}
