class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        HashSet<Integer> visited = new HashSet<>();
        int r = 0, c = 0;
        
        visited.add(0); 
        while (true) {
            char dir = grid[r][c];
            int nextR = r;
            int nextC = c;
            
            if (dir == 'L') nextC--;
            else if (dir == 'R') nextC++;
            else if (dir == 'U') nextR--;
            else if (dir == 'D') nextR++;
            
            if (nextR < 0 || nextR >= m || nextC < 0 || nextC >= n || visited.contains(nextR * n + nextC)) {
                break;
            }
            r = nextR;
            c = nextC;
            visited.add(r * n + c);
        }       
        return new int[] { r, c };
    }
}