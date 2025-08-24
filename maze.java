class Maze {
    int r, c;

    Maze(int r, int c) {
        this.r = r;
        this.c = c;
    }
}

class Solution {

    public int nearestExit(char[][] maze, int[] entrance) {
        Queue<Maze> ent = new LinkedList<>();
        int cnt = 0; 
        int R = maze.length;
        int C = maze[0].length;
        int E1 = entrance[0];
        int E2 = entrance[1];
        int[][] visited = new int[R][C];
        ent.add(new Maze(E1, E2));
        visited[E1][E2] = 1;

        // Movement directions
        int[][] diff = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

        while (!ent.isEmpty()) {
            int s = ent.size(); // Get current level size
            cnt++; // Increment BFS level count

            for (int ctr = 0; ctr < s; ctr++) { // Process all nodes at this level
                Maze xm = ent.poll();
                
                for (int i = 0; i < 4; i++) {
                    int adjR = xm.r + diff[i][0];
                    int adjC = xm.c + diff[i][1];

                    // Check bounds, validity, and whether visited
                    if (adjR >= 0 && adjR < R && adjC >= 0 && adjC < C && 
                        maze[adjR][adjC] == '.' && visited[adjR][adjC] == 0) {

                        // Check if the next cell is an exit (boundary)
                        if (adjR == 0 || adjR == R - 1 || adjC == 0 || adjC == C - 1) {
                            return cnt; // Return steps if it's an exit
                        }

                        ent.add(new Maze(adjR, adjC)); // Add to queue
                        visited[adjR][adjC] = 1; // Mark as visited
                    }
                }
            }
        }
        return -1; // No exit found
    }
}
