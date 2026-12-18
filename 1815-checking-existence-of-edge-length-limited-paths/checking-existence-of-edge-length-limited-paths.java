import java.util.Arrays;

class Solution {

    void sortByColumn(int[][] matrix, int col) {
        Arrays.sort(matrix, (rowA, rowB) -> Integer.compare(rowA[col], rowB[col]));
    }

    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        sortByColumn(edgeList, 2);

        int qLen = queries.length;
        int[][] indexedQueries = new int[qLen][4];
        for (int i = 0; i < qLen; i++) {
            indexedQueries[i][0] = queries[i][0];
            indexedQueries[i][1] = queries[i][1];
            indexedQueries[i][2] = queries[i][2];
            indexedQueries[i][3] = i;
        }
        sortByColumn(indexedQueries, 2);

        boolean[] ans = new boolean[qLen];
        DSU dsu = new DSU(n);
        int edgeIdx = 0;

        for (int[] query : indexedQueries) {
            int a = query[0];
            int b = query[1];
            int limit = query[2];
            int origIdx = query[3];

            while (edgeIdx < edgeList.length && edgeList[edgeIdx][2] < limit) {
                dsu.update(edgeList[edgeIdx][0], edgeList[edgeIdx][1]);
                edgeIdx++;
            }

            ans[origIdx] = (dsu.find(a) == dsu.find(b));
        }

        return ans;
    }
}

class DSU {
    int[] parent;
    int[] size;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void update(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa == pb) {
            return;
        }
        if (size[pa] > size[pb]) {
            parent[pb] = pa;
            size[pa] += size[pb];
        } else {
            parent[pa] = pb;
            size[pb] += size[pa];
        }
    }
}