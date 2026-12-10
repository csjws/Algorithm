import java.io.*;
import java.util.*;

public class Main {

    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        int cnt =1;

        while (true) {
            int n = Integer.parseInt(br.readLine());

            if (n == 0) break;

            int[][] list = new int[n][n];
            int[][] dist = new int[n][n];

            for (int i = 0; i < n; i++) {
                Arrays.fill(dist[i], Integer.MAX_VALUE);
            }

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine(), " ");
                for (int j = 0; j < n; j++) {
                    list[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

            dist[0][0] = list[0][0];
            pq.offer(new int[]{0, 0, list[0][0]});

            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int x = cur[0];
                int y = cur[1];
                int cost = cur[2];

                if (cost > dist[x][y]) continue;

                for (int i = 0; i < 4; i++) {
                    int nx = x + dx[i];
                    int ny = y + dy[i];

                    if (nx < 0 || nx >= n || ny < 0 || ny >= n) continue;

                    int sumcost = cost + list[nx][ny];

                    if (sumcost < dist[nx][ny]) {
                        dist[nx][ny] = sumcost;
                        pq.offer(new int[]{nx, ny, sumcost});
                    }
                }
            }

            System.out.println("Problem " + cnt + ": " + dist[n - 1][n - 1]);
            cnt++;
        }
    }


}

