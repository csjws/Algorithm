import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        boolean[] used = new boolean[26];

        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            int idx = -1;

            for (int j = 0; j < str.length(); j++) {
                if (j == 0 || str.charAt(j - 1) == ' ') {
                    char c = Character.toUpperCase(str.charAt(j));

                    if (!used[c - 'A']) {
                        idx = j;
                        break;
                    }
                }
            }

            if (idx == -1) {
                for (int j = 0; j < str.length(); j++) {
                    char c = Character.toUpperCase(str.charAt(j));

                    if (c == ' ') continue;

                    if (!used[c - 'A']) {
                        idx = j;
                        break;
                    }
                }
            }

            if (idx != -1) {
                char c = Character.toUpperCase(str.charAt(idx));
                used[c - 'A'] = true;

                sb.append(str, 0, idx);
                sb.append('[').append(str.charAt(idx)).append(']');
                sb.append(str.substring(idx + 1));
            } else {
                sb.append(str);
            }

            sb.append('\n');
        }

        System.out.print(sb);
    }


}

