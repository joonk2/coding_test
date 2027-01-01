import java.util.Queue;
import java.util.ArrayDeque;


class Solution {
    static int[] dr = {-1,1,0,0};
    static int[] dc = {0,0,-1,1};
    static int row, col;
    
    
    public int solution(String[] maps) {
        int answer = 0;
        
        row = maps.length;
        col = maps[0].length();
        char[][] arr = new char[row][col];
        int sr = -1;
        int sc = -1;
        int lever_r = -1;
        int lever_c = -1;
        int er = -1;
        int ec = -1;
        
        for (int r = 0; r < row; r++) {
            String str = maps[r];
            for (int c = 0; c < col; c++) {
                arr[r][c] = str.charAt(c);
                char ch = arr[r][c];
                if (ch == 'S') {
                    sr = r;
                    sc = c;
                }
                if (ch == 'L') {
                    lever_r = r;
                    lever_c = c;
                }
                if (ch == 'E') {
                    er = r;
                    ec = c;
                }
            }
        }
        
        
        
        // ------------ 2개의 bfs ----------------------
        
        // 1-1. 시작점 -> 레버
        boolean[][] visited_1 = new boolean[row][col];
        int cnt_1 = bfs(sr, sc, lever_r, lever_c, arr, visited_1);
        
        // 1-2. 조기종료 (-1 이면 끝)
        if (cnt_1 == -1) return -1;
        
        // 2-1. 레버 -> 끝점
        boolean[][] visited_2 = new boolean[row][col];
        int cnt_2 = bfs(lever_r, lever_c, er, ec, arr, visited_2);
        
        // 2-2. 조기종료 (-1 이면 끝)
        if (cnt_2 == -1) return -1;
        
        // 3. 답
        answer = cnt_1 + cnt_2;
        return answer;
    }
    
    
    
    // 4. 함수 (bfs)
    static int bfs(int start_r, int start_c, int end_r, int end_c, char[][] arr, boolean[][] visited) {
        
        // 4-1. q 생성후 첫 값 추가, 그리고 방문 처리
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[] {start_r, start_c, 0});
        visited[start_r][start_c] = true;
        
        // 4-2. q가 비지않을때까지 검사
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int cr = cur[0];
            int cc = cur[1];
            int cur_cnt = cur[2];
            
            // 4-3. 목표점 도달시 -> 현재횟수 반환 (어차피 bfs는 최소거리 보장)
            if (cr == end_r && cc == end_c) return cur_cnt;
            
            // 4-4. 그 외, 4방향 탐색
            for (int d = 0; d < 4; d++) {
                int nr = cr + dr[d];
                int nc = cc + dc[d];
                
                // 4-5. 범위 초과시 skip
                if (nr < 0 || nr >= row || nc < 0 || nc >= col) continue;
                
                // 4-6. 벽이거나 방문했으면 skip
                if (arr[nr][nc] == 'X' || visited[nr][nc]) continue;
                
                // 4-7. 범위안, 벽도아니면 -> q에 추가하고 방문처리
                q.add(new int[] {nr, nc, cur_cnt+1});
                visited[nr][nc] = true;
            }
        }
        
        
        // 4-8. 못지나가면 -1 반환
        return -1;
    }
        
        
}