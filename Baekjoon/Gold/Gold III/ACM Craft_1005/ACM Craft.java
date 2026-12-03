import java.io.*;
import java.util.*;
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for(int tc=1; tc<=T; tc++){
            st = new StringTokenizer(br.readLine()," ");

            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            int[] list = new int[n+1];

            st = new StringTokenizer(br.readLine()," ");
            for(int i=1; i<=n; i++){
                list[i] = Integer.parseInt(st.nextToken());
            }

            int[] indegree = new int[n+1];

            List<Integer>[] graph = new ArrayList[n+1];

            for(int i=1; i<=n; i++){
                graph[i] = new ArrayList<>();
            }

            for(int i=1; i<=k; i++){
                st = new StringTokenizer(br.readLine()," ");
                int from = Integer.parseInt(st.nextToken());
                int to = Integer.parseInt(st.nextToken());

                graph[from].add(to);
                indegree[to]++;
            }

            int w = Integer.parseInt(br.readLine());

            Queue<Integer> q = new ArrayDeque<>();

            int[] dist = new int[n+1];

            for(int i=1; i<=n; i++){
                if(indegree[i] ==0){
                    q.offer(i);
                    dist[i] = list[i];
                }
            }

            while(!q.isEmpty()){
                int cur = q.poll();

                for(int next : graph[cur]){
                    dist[next] = Math.max(dist[next], dist[cur] + list[next]);
                    indegree[next]--;

                    if(indegree[next]==0){
                        q.offer(next);
                    }

                }
            }

            sb.append(dist[w]).append('\n');

        }

        System.out.println(sb);
    }
}
