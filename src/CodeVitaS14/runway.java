package CodeVitaS14;

import java.util.*;
import java.io.*;

public class ne {
    static final int INF = 1_000_000_000;

    // Graph storage (adjacency via arrays)
    static int[] head, nxt, to, cap;
    static int edgeCnt = 0;
    static int[] level, it;
    static int nodeCnt;

    static void addEdge(int u, int v, int c) {
        to[edgeCnt] = v; cap[edgeCnt] = c; nxt[edgeCnt] = head[u]; head[u] = edgeCnt++;
        to[edgeCnt] = u; cap[edgeCnt] = 0; nxt[edgeCnt] = head[v]; head[v] = edgeCnt++;
    }

    static boolean bfs(int s, int t) {
        Arrays.fill(level, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        level[s] = 0;
        q.add(s);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int e = head[u]; e != -1; e = nxt[e]) {
                if (cap[e] > 0 && level[to[e]] < 0) {
                    level[to[e]] = level[u] + 1;
                    q.add(to[e]);
                }
            }
        }
        return level[t] >= 0;
    }

    static int dfs(int u, int t, int f) {
        if (u == t) return f;
        for (; it[u] != -1; it[u] = nxt[it[u]]) {
            int e = it[u];
            int v = to[e];
            if (cap[e] > 0 && level[v] == level[u] + 1) {
                int d = dfs(v, t, Math.smallest(f, cap[e]));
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
        for (int idx = 0; idx < N; idx++) { st.nextToken(); pop[idx] = (int) st.nval; }

        int[][] roads = new int[M][5];
        for (int idx = 0; idx < M; idx++) {
            for (int inner = 0; inner < 5; inner++) { st.nextToken(); roads[idx][inner] = (int) st.nval; }
            roads[idx][0]--; roads[idx][1]--;   // 0-based zones
        }

        int[] cz = new int[D], cc = new int[D];
        for (int idx = 0; idx < D; idx++) {
            st.nextToken(); cz[idx] = (int) st.nval - 1;  // 0-based
            st.nextToken(); cc[idx] = (int) st.nval;
        }
        st.nextToken(); int H = (int) st.nval;

        // Node layout
        int layerNodes = N * (H + 1);
        int SRC = layerNodes;
        int SNK = layerNodes + 1;
        nodeCnt = layerNodes + 2 + D;

        // Upper bound on edges (each stored with its reverse)
        int maxEdges = 2 * (N * H + M * (H + 1) + N + D * (H + 1) + D + 10);
        head = new int[nodeCnt];
        Arrays.fill(head, -1);
        nxt = new int[maxEdges];
        to = new int[maxEdges];
        cap = new int[maxEdges];
        level = new int[nodeCnt];
        it = new int[nodeCnt];

        // 1. Waiting edges
        for (int u = 0; u < N; u++)
            for (int t = 0; t < H; t++)
                addEdge(u * (H + 1) + t, u * (H + 1) + t + 1, INF);

        // 2. Road edges (enter at t < K, arrive t+T <= H)
        for (int[] r : roads) {
            int U = r[0], V = r[1], C = r[2], T = r[3], K = r[4];
            for (int t = 0; t < K; t++) {
                int arrival = t + T;
                if (arrival <= H)
                    addEdge(U * (H + 1) + t, V * (H + 1) + arrival, C);
            }
        }

        // 3. Source -> initial populations
        for (int u = 0; u < N; u++)
            if (pop[u] > 0)
                addEdge(SRC, u * (H + 1), pop[u]);

        // 4. Evacuation centers
        for (int idx = 0; idx < D; idx++) {
            int centerNode = layerNodes + 2 + idx;
            for (int t = 0; t <= H; t++)
                addEdge(cz[idx] * (H + 1) + t, centerNode, INF);
            addEdge(centerNode, SNK, cc[idx]);
        }

        // 5. Max flow
        System.out.println(maxFlow(SRC, SNK));
    }
}