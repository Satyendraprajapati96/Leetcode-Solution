class Solution {
    public int nearestValidPoint(int x, int y, int[][] points) {
        int bestIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < points.length; i++) {
            int xi = points[i][0];
            int yi = points[i][1];

            // A point is valid if it shares the same x or y coordinate
            if (xi == x || yi == y) {
                int distance = Math.abs(xi - x) + Math.abs(yi - y);

                // Strict less-than ensures we keep the smallest index on ties
                if (distance < minDistance) {
                    minDistance = distance;
                    bestIndex = i;
                }
            }
        }

        return bestIndex;
    }
}