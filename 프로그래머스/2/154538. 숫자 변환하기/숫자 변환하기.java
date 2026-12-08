import java.util.Queue;
import java.util.ArrayDeque;

class Solution {
    static boolean done = false;
    static int min_cnt = Integer.MAX_VALUE;
    
    public int solution(int x, int y, int n) {
        int answer = 0;
        bfs(x, y, n);
        
        if (min_cnt == Integer.MAX_VALUE) return -1;
        else answer = min_cnt;
        return answer;
    }
    
    // 함수 (bfs)
    static void bfs(int x, int y, int n) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[] visited = new boolean[y+1];
        
        int start_sum = x;
        int cnt = 0;
        q.add(new int[] {start_sum, y, cnt});
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int cur_sum = cur[0];
            int total = cur[1];
            int cur_cnt = cur[2];
            
            // bfs는 최소거리 보장하니까 탐색 종료
            if (cur_sum == total) {
                min_cnt = Math.min(cur_cnt, min_cnt);
                return;
            }
            
            if (cur_sum * 2 <= total && !visited[cur_sum * 2]) {
                int new_sum = cur_sum * 2;
                visited[new_sum] = true;
                q.add(new int[] {new_sum, total, cur_cnt+1});
            }
            if (cur_sum * 3 <= total && !visited[cur_sum * 3]) {
                int new_sum = cur_sum * 3;
                visited[new_sum] = true;
                q.add(new int[] {new_sum, total, cur_cnt+1});
            }
            if (cur_sum + n <= total && !visited[cur_sum + n]) {
                int new_sum = cur_sum + n;
                visited[new_sum] = true;
                q.add(new int[] {new_sum, total, cur_cnt+1});
            }
        }
        
        return;
    }
    
}