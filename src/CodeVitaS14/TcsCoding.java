package CodeVitaS14;

import java.util.*;

public class TcsCoding {

    static int[][] moves = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int rows = in.nextInt();
        int cols = in.nextInt();
        int maxOxy = in.nextInt();
        int keysCount = in.nextInt();
        in.nextLine();

        char[][] board = new char[rows][];
        int startR = 0, startC = 0;

        for (int r = 0; r < rows; r++) {
            board[r] = in.nextLine().trim().toCharArray();
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'S') {
                    startR = r;
                    startC = c;
                }
            }
        }
        in.close();

        int[][][][] minTime = new int[rows][cols][maxOxy + 1][1 << keysCount];
        for (int[][][] d3 : minTime) {
            for (int[][] d2 : d3) {
                for (int[] d1 : d2) {
                    Arrays.fill(d1, Integer.MAX_VALUE);
                }
            }
        }

        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minTime[startR][startC][maxOxy][0] = 0;
        queue.offer(new int[]{0, startR, startC, maxOxy, 0});

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int time = curr[0], r = curr[1], c = curr[2], oxy = curr[3], keyMask = curr[4];

            if (time > minTime[r][c][oxy][keyMask]) continue;
            if (board[r][c] == 'X') {
                System.out.print(time);
                return;
            }

            for (int[] dir : moves) {
                int nextR = r + dir[0];
                int nextC = c + dir[1];

                if (!isValid(nextR, nextC, rows, cols, board)) continue;

                int[] nextState = getNextState(board[nextR][nextC], oxy, keyMask, maxOxy, keysCount);
                if (nextState == null) continue; // Invalid move (e.g., no oxygen or missing key)

                int nextTime = time + nextState[0];
                int nextOxy = nextState[1];
                int nextMask = nextState[2];

                if (nextTime < minTime[nextR][nextC][nextOxy][nextMask]) {
                    minTime[nextR][nextC][nextOxy][nextMask] = nextTime;
                    queue.offer(new int[]{nextTime, nextR, nextC, nextOxy, nextMask});
                }
            }
        }

        System.out.print(-1);
    }

    static boolean isValid(int r, int c, int rows, int cols, char[][] board) {
        return r >= 0 && r < rows && c >= 0 && c < cols && board[r][c] != '#';
    }

    static int[] getNextState(char cell, int oxy, int mask, int maxOxy, int keysCount) {
        int cost = 1;
        if (cell == 'F') {
            if (oxy == 0) return null;
            oxy--;
            cost = 2;
        } else if (cell == 'M') {
            cost = 3;
        } else if (cell == 'O') {
            oxy = maxOxy;
        } else if (cell >= 'a' && cell < 'a' + keysCount) {
            mask |= (1 << (cell - 'a'));
        } else if (cell >= 'A' && cell < 'A' + keysCount) {
            if ((mask & (1 << (cell - 'A'))) == 0) return null;
        }
        return new int[]{cost, oxy, mask};
    }
}