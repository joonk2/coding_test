class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = new int[2];
        
        int row = park.length;
        int col = park[0].length();
        char[][] arr = new char[row][col];
        
        int sr = -1;
        int sc = -1;
        for (int r = 0; r < row; r++) {
            String p = park[r];
            for (int c = 0; c < col; c++) {
                arr[r][c] = p.charAt(c);
                if (arr[r][c] == 'S') {
                    sr = r;
                    sc = c;
                }
            }
        }
        
        int cr = sr;
        int cc = sc;
        for (int i = 0; i < routes.length; i++) {
            String[] cur = routes[i].split(" ");
            char cur_d = cur[0].charAt(0);
            int cur_move = Integer.parseInt(cur[1]);
            int original_r = cr;
            int original_c = cc;
            
            boolean not_able_to_move = false;
            for (int j = 0; j < cur_move; j++) {
                int dr = -999;
                int dc = -999;
                if (cur_d == 'E') {
                    dr = 0;
                    dc = 1;
                }
                else if (cur_d == 'W') {
                    dr = 0;
                    dc = -1;
                }
                else if (cur_d == 'N') {
                    dr = -1;
                    dc = 0;
                }
                else if (cur_d == 'S') {
                    dr = 1;
                    dc = 0;
                }
                
                int nr = cr + dr;
                int nc = cc + dc;
                
                if (nr < 0 || nr >= row || nc < 0 || nc >= col) {
                    not_able_to_move = true;
                    break;
                }
                if (arr[nr][nc] == 'X') {
                    not_able_to_move = true;
                    break;
                }
                
                cr = nr;
                cc = nc;
            }
            
            if (not_able_to_move) {
                cr = original_r;
                cc = original_c;
            }
        }
        
        answer[0] = cr;
        answer[1] = cc;
        return answer;
    }
}