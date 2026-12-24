import java.util.*;
import java.io.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = null;
		
		int n = Integer.parseInt(br.readLine());
		
		int[][] list = new int[n][2];
		
		for(int i=0; i<n; i++) {
			st = new StringTokenizer(br.readLine()," ");
			list[i][0] = Integer.parseInt(st.nextToken());
			list[i][1] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(list,(a,b)->Integer.compare(a[0], b[0]));
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		for(int i=0; i<n; i++) {
			pq.offer(list[i][1]);
			
			if(pq.size()>list[i][0]) {
				pq.poll();
			}
		}
		
		int sum =0;
		
		while(!pq.isEmpty()) {
			sum += pq.poll();
		}
		System.out.println(sum);
	}
	

}
