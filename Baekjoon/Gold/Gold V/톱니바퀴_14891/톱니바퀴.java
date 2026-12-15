import java.io.*;
import java.util.*;

public class Main {

    static int k, result;
    static int[][] list;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        list = new int[5][8];

        for (int i = 1; i <= 4; i++) {
            String str = br.readLine();

            for (int j = 0; j < 8; j++) {
                list[i][j] = str.charAt(j) - '0';
            }
        }

        k = Integer.parseInt(br.readLine());

        result = 0;

        for (int i = 0; i < k; i++) {

            st = new StringTokenizer(br.readLine());

            int move = Integer.parseInt(st.nextToken());
            int cmd = Integer.parseInt(st.nextToken());

            int[] dir = new int[5];
            dir[move] = cmd;

            // 왼쪽
            for (int j = move; j > 1; j--) {
                if (list[j][6] != list[j - 1][2]) {
                    dir[j - 1] = -dir[j];
                } else break;
            }

            // 오른쪽
            for (int j = move; j < 4; j++) {
                if (list[j][2] != list[j + 1][6]) {
                    dir[j + 1] = -dir[j];
                } else break;
            }

            // 회전
            for (int j = 1; j <= 4; j++) {
                if (dir[j] == 1) {
                    rotateclockwise(j);
                } else if (dir[j] == -1) {
                    rotatecounterclockwise(j);
                }
            }
        }

        for (int i = 1; i <= 4; i++) {
            if (list[i][0] == 1) {
                result += (1 << (i - 1));
            }
        }

        System.out.println(result);
    }

    // 시계 방향 회전
    static void rotateclockwise(int idx) {

        int temp = list[idx][7];

        for (int i = 7; i > 0; i--) {
            list[idx][i] = list[idx][i - 1];
        }

        list[idx][0] = temp;
    }

    // 반시계 방향 회전
    static void rotatecounterclockwise(int idx) {

        int temp = list[idx][0];

        for (int i = 0; i < 7; i++) {
            list[idx][i] = list[idx][i + 1];
        }

        list[idx][7] = temp;
    }
}