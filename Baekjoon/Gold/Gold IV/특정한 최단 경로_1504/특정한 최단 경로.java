import java.io.*;
import java.util.*;

public class Main {

    static int n, e;
    static List<int[]>[] graph;
    static final int INF = 200_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        e = Integer.parseInt(st.nextToken());

        graph = new ArrayList[n+1];

        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<e; i++){
            st = new StringTokenizer(br.readLine(), " ");
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            graph[a].add(new int[]{b,c});
            graph[b].add(new int[]{a,c});
        }

        st = new StringTokenizer(br.readLine(), " ");
        int v1 = Integer.parseInt(st.nextToken());
        int v2 = Integer.parseInt(st.nextToken());

        int[] dist = dijkstra(1);
        int[] distv1 = dijkstra(v1);
        int[] distv2 = dijkstra(v2);

        // 1 -> v1 -> v2 -> n
        int path1 = dist[v1] + distv1[v2] + distv2[n];

        // 1 -> v2 -> v1 -> n
        int path2 = dist[v2]+distv2[v1] + distv1[n];

        int result = Math.min(path1, path2);

        System.out.println(result >= INF ? -1 : result);
    }

    static int[] dijkstra(int idx) {

        int[] dist = new int[n + 1];

        Arrays.fill(dist, INF);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        dist[idx] = 0;
        pq.offer(new int[]{idx, 0});

        while (!pq.isEmpty()) {

            int[] cur = pq.poll();

            int node = cur[0];
            int cost = cur[1];

            if (dist[node] < cost) {
                continue;
            }

            for (int[] next : graph[node]) {

                int nextnode = next[0];
                int nextcost = cost + next[1];

                if (dist[nextnode] > nextcost) {

                    dist[nextnode] = nextcost;

                    pq.offer(new int[]{nextnode, nextcost});
                }
            }
        }

        return dist;
    }
}