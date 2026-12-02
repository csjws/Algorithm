import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = null;
		StringBuilder sb = new StringBuilder();
		
		st = new StringTokenizer(br.readLine()," ");
		int v = Integer.parseInt(st.nextToken());
		int e = Integer.parseInt(st.nextToken());
		
		int k = Integer.parseInt(br.readLine());
		
		List<int[]>[] graph = new ArrayList[v+1];
		
		int[] dist = new int[v+1];
		Arrays.fill(dist, Integer.MAX_VALUE);
		
		for(int i=1; i<=v; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for(int i=0; i<e; i++) {
			st = new StringTokenizer(br.readLine()," ");
			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());
			
			graph[from].add(new int[] {to,cost});
		}
		
		PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1], b[1]));
		
		dist[k] = 0;
		
		pq.offer(new int[] {k,0});
		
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
		
		for (int i = 1; i <= v; i++) {
		    if (dist[i] == Integer.MAX_VALUE) {
		        sb.append("INF");
		    } else {
		        sb.append(dist[i]);
		    }
		    sb.append('\n');
		}

		System.out.print(sb);
		

	}

}
