import java.util.*;

class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int[][] litterId = new int[m][n];
        for (int[] row : litterId) {
            Arrays.fill(row, -1);
        }

        int startRow = 0, startCol = 0;
        int litterCount = 0;

        // Find starting position and assign IDs to litter
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = classroom[i].charAt(j);

                if (ch == 'S') {
                    startRow = i;
                    startCol = j;
                } else if (ch == 'L') {
                    litterId[i][j] = litterCount++;
                }
            }
        }

        int fullMask = (1 << litterCount) - 1;

        if (fullMask == 0) {
            return 0;
        }

        // best[mask][row][col] = maximum remaining energy
        // seen at this position with this collected-litter mask
        int[][][] best = new int[1 << litterCount][m][n];

        for (int[][] grid : best) {
            for (int[] row : grid) {
                Arrays.fill(row, -1);
            }
        }

        // State: row, col, remainingEnergy, mask
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{startRow, startCol, energy, 0});
        best[0][startRow][startCol] = energy;

        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] state = queue.poll();

                int r = state[0];
                int c = state[1];
                int e = state[2];
                int mask = state[3];

                if (mask == fullMask) {
                    return moves;
                }

                // An earlier state may have reached here
                // with more energy and at least as few moves.
                if (e < best[mask][r][c]) {
                    continue;
                }

                if (e == 0) {
                    continue;
                }

                for (int[] dir : directions) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if (nr < 0 || nr >= m ||
                        nc < 0 || nc >= n) {
                        continue;
                    }

                    char cell = classroom[nr].charAt(nc);

                    if (cell == 'X') {
                        continue;
                    }

                    int newEnergy = e - 1;
                    int newMask = mask;

                    // Recharge energy
                    if (cell == 'R') {
                        newEnergy = energy;
                    }

                    // Collect litter
                    if (cell == 'L') {
                        int id = litterId[nr][nc];
                        newMask |= (1 << id);
                    }

                    if (newEnergy > best[newMask][nr][nc]) {
                        best[newMask][nr][nc] = newEnergy;

                        queue.offer(new int[]{
                            nr, nc, newEnergy, newMask
                        });
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}