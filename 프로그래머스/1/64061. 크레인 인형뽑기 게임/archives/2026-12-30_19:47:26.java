import java.util.Arrays;
import java.util.ArrayDeque;
import java.util.Deque;


class Solution {
    public int solution(int[][] board, int[] moves) {
        
        // 1. 배열
        int N = board.length;
        int[][] arr = new int[N][N];
        for (int r = 0; r < N; r++) {
            int[] col = board[r];
            for (int c = 0; c < col.length; c++) {
                arr[r][c] = col[c];
            }
        }
        
        // 2. 각 idx별 인형깊이 배열 생성
        int[] depth = new int[N];
        for (int c = 0; c < N; c++) {
            int r = 0;
            while (arr[r][c] == 0) {
                if (arr[r][c] != 0) break;
                r++;
            }
            depth[c] = r;
        }
        
        // 3. 인형뽑기 (덱) 시작
        Deque<Integer> doll_deque = new ArrayDeque<>();
        int cnt = 0;
        for (int i = 0; i < moves.length; i++) {
            int c = moves[i]-1;
            int r = depth[c];
            // 3-1. 그 칸에 인형 비었으면 skip
            if (r == N) continue;
            
            // 3-2. 그 칸에 인형이 있다면 인형 덱에 추가하고 한칸 밀려남
            int cur_doll = arr[r][c];
            doll_deque.add(cur_doll);
            depth[c]++;
            
            // 3-3. 2개이상일때 검사
            if (doll_deque.size() >= 2) {
                int first_val = doll_deque.pollLast();
                int second_val = doll_deque.pollLast();
                
                // 3-4. 만약 2개 같으면 cnt += 2
                if (first_val == second_val) cnt += 2;
                
                // 3-5. 같지않으면 다시 추가
                else if (first_val != second_val) {
                    doll_deque.add(second_val);
                    doll_deque.add(first_val);
                }
            }
            
        }
        
        // 4. 답
        return cnt;
    }
}