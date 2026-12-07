import java.io.*;
import java.util.*;

public class Main {

    static int[] dx = {-1, 1, 0, 0, 0, 0};
    static int[] dy = {0, 0, -1, 1, 0, 0};
    static int[] dz = {0, 0, 0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        st = new StringTokenizer(br.readLine(), " ");
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        int[][][] list = new int[h][n][m];

        Queue<int[]> q = new ArrayDeque<>();

        for(int k = 0; k<h; k++){
            for(int i=0; i<n; i++){
                st = new StringTokenizer(br.readLine(), " ");
                for(int j=0; j<m; j++){
                    list[k][i][j] = Integer.parseInt(st.nextToken());
                    if(list[k][i][j] == 1){
                        q.offer(new int[]{k,i,j,0});
                    }
                }
            }
        }

        int result = 0;

        while(!q.isEmpty()){
            int[] cur = q.poll();

            int z = cur[0];
            int x = cur[1];
            int y = cur[2];
            int cost = cur[3];

            result = Math.max(cost,result);

            for(int i=0; i<6; i++){
                int nz = z + dz[i];
                int nx = x +dx[i];
                int ny = y + dy[i];

                if (nz < 0 || nz >= h || nx < 0 || nx >= n || ny < 0 || ny >= m) continue;

                if(list[nz][nx][ny] !=0) continue;

                list[nz][nx][ny] = 1;

                q.offer(new int[]{nz, nx, ny, cost+1});
            }
        }

        for (int k = 0; k < h; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (list[k][i][j] == 0) {
                        System.out.println(-1);
                        return;
                    }
                }
            }
        }

        System.out.println(result);
    }


}

