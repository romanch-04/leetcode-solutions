
class Solution {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        // Step 1: Initialize DSU
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Step 2: Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Step 3: Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(parent, restriction[0]);
                int y = find(parent, restriction[1]);

                if ((x == rootU && y == rootV) ||
                    (x == rootV && y == rootU)) {

                    canMerge = false;
                    break;
                }
            }

            // Step 4: Merge if no restriction is violated
            if (canMerge) {

                parent[rootV] = rootU;

                result[i] = true;
            }
            else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find operation with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
