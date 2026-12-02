import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = null;
		StringBuilder sb = new StringBuilder();
		
		st = new StringTokenizer(br.readLine()," ");
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		
		
		List<int[]>[] graph = new ArrayList[n+1];
		
		int[] dist = new int[n+1];
		Arrays.fill(dist, Integer.MAX_VALUE);
		
		for(int i=1; i<=n; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for(int i=0; i<m; i++) {
			st = new StringTokenizer(br.readLine()," ");
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());
			
			graph[from].add(new int[] {to,cost});
			graph[to].add(new int[] {from,cost});
		}
		
		PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1], b[1]));
		
		dist[1] = 0;
		
		pq.offer(new int[] {1,0});
		
		while(!pq.isEmpty()) {
			int[] cur = pq.poll();
			int node = cur[0];
			int cost = cur[1];
			
			if(cost> dist[node]) continue;
			
			for(int[] next : graph[node]) {
				int nextnode = next[0];
				int nextcost = next[1];
				
				int sumcost = cost + nextcost;
				
				if(sumcost<dist[nextnode]) {
					dist[nextnode] = sumcost;
					pq.offer(new int[] {nextnode,sumcost});
				}
				
			}
		}
		
		sb.append(dist[n]);
		
		System.out.print(sb);
		

	}

}
