import java.util.*;
import java.io.*;



public class Main {
    static int N;
    static PriorityQueue<Integer> lowQ, highQ;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        N = Integer.parseInt(br.readLine());
        lowQ = new PriorityQueue<>(Collections.reverseOrder());
        highQ = new PriorityQueue<>();
        
        lowQ.add(Integer.parseInt(br.readLine()));
        sb.append(lowQ.peek()).append("\n");
        
        for(int i = 1; i < N; i++) {
        	int num = Integer.parseInt(br.readLine());
        	if(num > lowQ.peek()) {
        		highQ.add(num);
        	}
        	else if(num <= lowQ.peek()) {
        		lowQ.add(num);
        	}
        	
        	if(highQ.size() > lowQ.size()) {
        		lowQ.add(highQ.poll());
        	}
        	else if(lowQ.size() > highQ.size() + 1) {
        		highQ.add(lowQ.poll());
        	}
        	
        	sb.append(lowQ.peek()).append("\n");
        }
        System.out.println(sb);
        
    }

}