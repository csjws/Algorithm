import java.util.*;
import java.io.*;

public class Main {
    
    static int n,m,result;
    static int[][] list;
    static List<int[]> house = new ArrayList<>();
    static List<int[]> chicken = new ArrayList<>();
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        
        st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        list = new int[n][n];
        
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            for(int j=0; j<n; j++) {
                list[i][j] = Integer.parseInt(st.nextToken());
                if (list[i][j] == 1) {
                    house.add(new int[]{i, j});
                }

                if (list[i][j] == 2) {
                    chicken.add(new int[]{i, j});
                }
            }
        }
        
        visited = new boolean[chicken.size()];
        result = Integer.MAX_VALUE;

        dfs(0, 0);

        System.out.println(result);
        
    }
    
    static void dfs(int idx, int cnt) {
        if (cnt == m) {
            calculate();
            return;
        }

        for (int i = idx; i < chicken.size(); i++) {
            visited[i] = true;
            dfs(i + 1, cnt + 1);
            visited[i] = false;
        }
    }
    
    static void calculate() {
        int sum = 0;

        for (int[] h : house) {
            int min = Integer.MAX_VALUE;
            for (int i = 0; i < chicken.size(); i++) {
                if (!visited[i]) continue;
                
                int[] c = chicken.get(i);

                int dist = Math.abs(h[0] - c[0])+ Math.abs(h[1] - c[1]);

                min = Math.min(min, dist);
            }

            sum += min;
        }

        result = Math.min(result, sum);
    }

}
