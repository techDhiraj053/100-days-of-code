class Solution {

    List<Integer>[] graph;
    int[] state;

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        graph = new ArrayList[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] p : prerequisites) {
            graph[p[1]].add(p[0]);
        }

        state = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (dfs(i))
                    return false;
            }
        }

        return true;
    }

    private boolean dfs(int node) {

        // Cycle found
        if (state[node] == 1)
            return true;

        // Already processed
        if (state[node] == 2)
            return false;

        state[node] = 1;

        for (int nei : graph[node]) {
            if (dfs(nei))
                return true;
        }

        state[node] = 2;

        return false;
    }
}