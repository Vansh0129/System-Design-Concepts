package CodeVitaS14;

import java.util.*;
import java.io.*;

public class newd {
    static final int INF = 1_000_000_000;

    static int[] head, nxt, to, cap;
    static int edgeCnt = 0;
    static int[] level, it;
    static int nodeCnt;

    static void addEdge(int i, int v, int c) {
        to[edgeCnt] = v; cap[edgeCnt] = c; nxt[edgeCnt] = head[i]; head[i] = edgeCnt++;
        to[edgeCnt] = i; cap[edgeCnt] = 0; nxt[edgeCnt] = head[v]; head[v] = edgeCnt++;
    }

    static boolean bfs(int s, int t) {
        Arrays.fill(level, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        level[s] = 0;
        q.add(s);
        while (!q.isEmpty()) {
            int i = q.poll();
            for (int e = head[i]; e != -1; e = nxt[e]) {
                if (cap[e] > 0 && level[to[e]] < 0) {
                    level[to[e]] = level[i] + 1;
                    q.add(to[e]);
                }
            }
        }
        return level[t] >= 0;
    }

    static int dfs(int i, int t, int f) {
        if (i == t) return f;
        for (; it[i] != -1; it[i] = nxt[it[i]]) {
            int e = it[i];
            int v = to[e];
            if (cap[e] > 0 && level[v] == level[i] + 1) {
                int d = dfs(v, t, Math.min(f, cap[e]));
                if (d > 0) {
                    cap[e] -= d;
                    cap[e ^ 1] += d;
                    return d;
                }
            }
        }
        return 0;
    }

    static long maxFlow(int s, int t) {
        long flow = 0;
        while (bfs(s, t)) {
            System.arraycopy(head, 0, it, 0, nodeCnt);
            int f;
            while ((f = dfs(s, t, INF)) > 0) flow += f;
        }
        return flow;
    }

    public static void main(String[] args) throws IOException {
        StreamTokenizer st = new StreamTokenizer(new BufferedInputStream(System.in));
        st.nextToken(); int N = (int) st.nval;
        st.nextToken(); int M = (int) st.nval;
        st.nextToken(); int S = (int) st.nval;
        st.nextToken(); int D = (int) st.nval;

        int[] pop = new int[N];
        for (int i = 0; i < N; i++) { st.nextToken(); pop[i] = (int) st.nval; }

        int[][] roads = new int[M][5];
        for (int i = 0; i < M; i++) {
            for (int inner = 0; inner < 5; inner++) { st.nextToken(); roads[i][inner] = (int) st.nval; }
            roads[i][0]--; roads[i][1]--;
        }

        int[] cz = new int[D], cc = new int[D];
        for (int i = 0; i < D; i++) {
            st.nextToken(); cz[i] = (int) st.nval - 1;
            st.nextToken(); cc[i] = (int) st.nval;
        }
        st.nextToken(); int H = (int) st.nval;

        int layerNodes = N * (H + 1);
        int SRC = layerNodes;
        int SNK = layerNodes + 1;
        nodeCnt = layerNodes + 2 + D;

        int maxEdges = 2 * (N * H + M * (H + 1) + N + D * (H + 1) + D + 10);
        head = new int[nodeCnt];
        Arrays.fill(head, -1);
        nxt = new int[maxEdges];
        to = new int[maxEdges];
        cap = new int[maxEdges];
        level = new int[nodeCnt];
        it = new int[nodeCnt];

        // 1. Waiting edges
        for (int i = 0; i < N; i++)
            for (int t = 0; t < H; t++)
                addEdge(i * (H + 1) + t, i * (H + 1) + t + 1, INF);

        for (int[] r : roads) {
            int U = r[0], V = r[1], C = r[2], T = r[3], K = r[4];
            for (int t = 0; t < K; t++) {
                int arrival = t + T;
                if (arrival <= H)
                    addEdge(U * (H + 1) + t, V * (H + 1) + arrival, C);
            }
        }

        for (int i = 0; i < N; i++)
            if (pop[i] > 0)
                addEdge(SRC, i * (H + 1), pop[i]);

        for (int i = 0; i < D; i++) {
            int centerNode = layerNodes + 2 + i;
            for (int t = 0; t <= H; t++)
                addEdge(cz[i] * (H + 1) + t, centerNode, INF);
            addEdge(centerNode, SNK, cc[i]);
        }

        System.out.println(maxFlow(SRC, SNK));
    }
}