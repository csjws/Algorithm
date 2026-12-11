import java.io.*;
import java.util.*;

public class Main {

    static int n,m,x,result;
    static ArrayList<int[]>[] graph;
    static ArrayList<int[]>[] reverseGraph;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine()," ");
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        x = Integer.parseInt(st.nextToken());

        graph = new ArrayList[n+1];
        reverseGraph = new ArrayList[n + 1];

        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
            reverseGraph[i] = new ArrayList<>();
        }

        for(int i=0; i<m; i++){
            st = new StringTokenizer(br.readLine(), " ");
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            graph[from].add(new int[]{to,cost});
            reverseGraph[to].add(new int[]{from, cost});
        }

        int[] go = dijkstra(reverseGraph, x);
        int[] back = dijkstra(graph, x);

        result = 0;

        for (int i = 1; i <= n; i++) {
            if (go[i] == Integer.MAX_VALUE || back[i] == Integer.MAX_VALUE) {
                continue;
            }

            result = Math.max(result, go[i] + back[i]);
        }

        System.out.println(result);

    }

    static int[] dijkstra(List<int[]>[] graph,int idx){
        int[] dist = new int[n+1];

        Arrays.fill(dist,Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

        dist[idx] =0;

        pq.offer(new int[]{idx,0});

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int node = cur[0];
            int cost = cur[1];

            if(cost > dist[node]) continue;

            for(int[] next: graph[node]){
                int nextnode = next[0];
                int nextcost = next[1];

                int sumcost = cost+nextcost;

                if(sumcost<dist[nextnode]){
                    dist[nextnode]=  sumcost;
                    pq.offer(new int[]{nextnode,sumcost});
                }
            }
        }
        return dist;
    }

}

