import java.io.*;
import java.util.*;

public class Main {

    static int r, c;
    static char[][] list;

    // 오위, 오, 오아
    static int[] dr = {-1, 0, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        list = new char[r][c];

        for (int i = 0; i < r; i++) {
            list[i] = br.readLine().toCharArray();
        }

        int result = 0;

        for (int i = 0; i < r; i++) {
            if (dfs(i, 0)) {
                result++;
            }
        }

        System.out.println(result);
    }

    static boolean dfs(int x, int y) {

        list[x][y] = 'x';

        if (y == c - 1) {
            return true;
        }

        for (int i = 0; i < 3; i++) {
            int nx = x + dr[i];
            int ny = y + 1;

            if (nx < 0 || nx >= r || ny >= c) {
                continue;
            }

            if (list[nx][ny] == 'x') {
                continue;
            }

            if (dfs(nx, ny)) {
                return true;
            }
        }

        return false;
    }
}

