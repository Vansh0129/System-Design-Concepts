package CodeVitaS14;//package LLD.DesignPrincipal.BehaviouralPattern;
//
//
//import java.util.*;
//
//public class problemValid {
//    static int n, m, T;
//    static char[][] grid;
//    static boolean[][][] blocked;
//    static boolean[][] isVisited;
//    static char[] Current;
//    static String found = "";
//    static int count = 0;
//    static final int[] delRow = {0,-1,0,1}, delCol = {-1,0,1,0};
//
//    static boolean isValid(int r, int c, int rows, int cols) {
//        return r >= 0 && r < rows && c >= 0 && c<cols ;
//    }
//
//    static void dfs(int r, int c, int t) {
//        Current[t - 1] = grid[r][c];
//        if (t == T) {
//            count++;
//            if (count == 1) found = new String(Current);
//            return;
//        }
//        isVisited[r][c] = true;
//        for (int d = 0; d < 4 && count < 2; d++) {
//            int nr = r + delRow[d], nc = c + delCol[d];
//            if (!isValid(nr,nc,n,m)) continue;
//            if (isVisited[nr][nc] || blocked[t + 1][nr][nc]) continue;
//            dfs(nr, nc, t + 1);
//        }
//        isVisited[r][c] = false;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        n = sc.nextInt();
//        m = sc.nextInt();
//        grid = new char[n][m];
//        int filled = 0;
//        while (filled < n * m) {
//            String s = sc.next();
//            for (char ch : s.toCharArray()) {
//                if (filled < n * m) { grid[filled / m][filled % m] = ch; filled++; }
//            }
//        }
//        T = sc.nextInt();
//        int K = sc.nextInt();
//
//        int[][][] diff = new int[T + 2][][];
//        for (int k = 0; k < K; k++) {
//            int t = sc.nextInt();
//            int r1 = sc.nextInt() - 1, c1 = sc.nextInt() - 1;
//            int r2 = sc.nextInt() - 1, c2 = sc.nextInt() - 1;
//            long area = (long) (r2 - r1 + 1) * (c2 - c1 + 1);
//            int len = area > 4 ? 2 : 1;
//            for (int x = t; x < t + len; x++) {
//                if (x < 1 || x > T) continue;
//                if (diff[x] == null) diff[x] = new int[n + 1][m + 1];
//                diff[x][r1][c1]++;
//                diff[x][r2 + 1][c1]--;
//                diff[x][r1][c2 + 1]--;
//                diff[x][r2 + 1][c2 + 1]++;
//            }
//        }
//
//        blocked = new boolean[T + 2][n][m];
//        for (int x = 1; x <= T; x++) {
//            if (diff[x] == null) continue;
//            int[][] a = diff[x];
//            for (int i = 0; i < n; i++)
//                for (int j = 0; j < m; j++) {
//                    if (i > 0) a[i][j] += a[i - 1][j];
//                    if (j > 0) a[i][j] += a[i][j - 1];
//                    if (i > 0 && j > 0) a[i][j] -= a[i - 1][j - 1];
//                    blocked[x][i][j] = a[i][j] >= 2;
//                }
//        }
//
//        if ((long) T > (long) n * m) { System.out.println("Impossible"); return; }
//
//        isVisited = new boolean[n][m];
//        Current = new char[T];
//        for (int i = 0; i < n && count < 2; i++)
//            for (int j = 0; j < m && count < 2; j++)
//                if (!blocked[1][i][j]) dfs(i, j, 1);
//
//        System.out.println(count == 1 ? found : "Impossible");
//    }
//}
import java.util.*;

public class Main {
    static int rows, cols, steps;
    static char[][] board;
    static boolean[][][] closed;
    static boolean[][] seen;
    static char[] buffer;
    static String answer = "";
    static int matches = 0;

    static boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    static boolean canMove(int r, int c, int nextStep) {
        if (!inBounds(r, c)) {
            return false;
        }
        return !seen[r][c] && !closed[nextStep][r][c];
    }

    static void search(int r, int c, int step) {
        buffer[step - 1] = board[r][c];
        if (step == steps) {
            matches++;
            if (matches == 1) {
                answer = String.valueOf(buffer);
            }
            return;
        }

        seen[r][c] = true;
        int[][] moves = {{0, -1}, {-1, 0}, {0, 1}, {1, 0}};
        for (int[] mv : moves) {
            if (matches >= 2) {
                break;
            }
            int nr = r + mv[0];
            int nc = c + mv[1];
            if (canMove(nr, nc, step + 1)) {
                search(nr, nc, step + 1);
            }
        }
        seen[r][c] = false;
    }

    static void buildBlockedMap(Scanner sc, int queries) {
        int[][][] gridDiff = new int[steps + 2][][];
        for (int q = 0; q < queries; q++) {
            int startT = sc.nextInt();
            int top = sc.nextInt() - 1;
            int left = sc.nextInt() - 1;
            int bottom = sc.nextInt() - 1;
            int right = sc.nextInt() - 1;

            long size = (long)(bottom -top + 1) * (right - left + 1);
            int span = (size > 4) ? 2:1;

            for (int t = startT; t < startT + span; t++) {
                if (t < 1 || t > steps)
                    continue;
                if (gridDiff[t] == null) gridDiff[t] = new int[rows + 1][cols + 1];

                gridDiff[t][top][left]++;
                gridDiff[t][bottom + 1][left]--;
                gridDiff[t][top][right + 1]--;
                gridDiff[t][bottom + 1][right + 1]++;
            }
        }

        closed = new boolean[steps + 2][rows][cols];
        for (int t = 1; t <= steps; t++) {
            if (gridDiff[t] == null) {
                continue;
            }
            int[][] pref = gridDiff[t];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (i > 0) pref[i][j] += pref[i - 1][j];
                    if (j > 0) pref[i][j] += pref[i][j - 1];
                    if (i > 0 && j > 0) pref[i][j] -= pref[i - 1][j - 1];
                    closed[t][i][j] = pref[i][j] >= 2;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        rows = sc.nextInt();
        cols = sc.nextInt();
        board = new char[rows][cols];

        int idx = 0;
        int totalCells = rows * cols;
        while (idx < totalCells) {
            String token = sc.next();
            for (int k = 0; k < token.length() && idx < totalCells; k++) {
                board[idx / cols][idx % cols] = token.charAt(k);
                idx++;
            }
        }

        steps = sc.nextInt();
        int queries = sc.nextInt();
        buildBlockedMap(sc, queries);

        if ((long) steps > (long) rows * cols) {
            System.out.println("Impossible");
            return;
        }

        seen = new boolean[rows][cols];
        buffer = new char[steps];

        for (int i = 0; i < rows; i++) {
            if (matches >= 2) break;
            for (int j = 0; j < cols; j++) {
                if (matches >= 2) break;
                if (!closed[1][i][j]) {
                    search(i, j, 1);
                }
            }
        }

        if (matches == 1) {
            System.out.println(answer);
        } else {
            System.out.println("Impossible");
        }
    }
}