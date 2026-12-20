
import java.io.*;
import java.util.*;

public class Main {

    static int n, m;
    static int[][] grid;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        grid = new int[n][m];

        int cheesecnt = 0;

        for (int i = 0; i < n; i++) {

            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++) {

                grid[i][j] = Integer.parseInt(st.nextToken());

                if (grid[i][j] == 1) {
                    cheesecnt++;
                }
            }
        }

        int time = 0;
        int lastcheese = 0;

        // 치즈가 모두 녹을 때까지 반복
        while (cheesecnt > 0) {

            // 녹기 전 치즈 개수 저장
            lastcheese = cheesecnt;

            // 이번 시간에 녹은 치즈 개수 차감
            cheesecnt -= meltCheese();

            time++;
        }

        System.out.println(time);
        System.out.println(lastcheese);
    }

    //외부 공기와 접촉한 치즈 녹이기
    static int meltCheese() {

        boolean[][] visited = new boolean[n][m];

        Queue<Point> q = new ArrayDeque<>();

        //0,0은 항상 외부 공기
        q.offer(new Point(0, 0));
        visited[0][0] = true;

        // 이번 시간에 녹을 치즈 저장
        List<Point> melting = new ArrayList<>();

        while (!q.isEmpty()) {
            Point cur = q.poll();
            for (int i = 0; i < 4; i++) {

                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;

                if (visited[nx][ny]) continue;

                visited[nx][ny] = true;

                // 치즈라면 녹일 리스트에 추가
                if (grid[nx][ny] == 1) {
                    melting.add(new Point(nx, ny));
                } else {
                    // 공기라면 계속 탐색
                    q.offer(new Point(nx, ny));
                }
            }
        }

        //치즈를 한꺼번에 녹이기
        for (Point p : melting) {
            grid[p.x][p.y] = 0;
        }
        // 이번 시간에 녹은 치즈 개수 반환
        return melting.size();
    }
}
