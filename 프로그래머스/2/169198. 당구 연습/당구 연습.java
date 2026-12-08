class Solution {
    public int[] solution(int m, int n, int startX, int startY, int[][] balls) {
        int N = balls.length;
        int[] answer = new int[N];
        
        int idx = 0;
        int sx = startX;
        int sy = startY;
        
        // 상, 하 좌, 우 -> 부딛혔을 때 각 최소거리 비교
        while (idx < N) {
            int[] cur = balls[idx];
            int ex = cur[0];
            int ey = cur[1];
            int min_val = Integer.MAX_VALUE;
            
            
            // 1. 상, 하, 좌, 우
            
            // 1-1. 상 (일직선x or 일직선ㅇ)
            if (sx != ex || (sx == ex && sy > ey) ) {
                int new_sx = sx;
                int new_sy = 2 * n - sy;
                int x = Math.abs(new_sx - ex);
                int y = Math.abs(new_sy - ey);
                int temp_val = (x * x) + (y * y);
                min_val = Math.min(temp_val, min_val);
            }
            // 1-2. 하 (일직선x or 일직선ㅇ)
            if (sx != ex || (sx == ex && sy < ey) ) {
                int new_sx = sx;
                int new_sy = -sy;
                int x = Math.abs(new_sx - ex);
                int y = Math.abs(new_sy - ey);
                int temp_val = (x*x) + (y*y);
                min_val = Math.min(temp_val, min_val);
            }
            // 1-3. 좌 (일직선x or 일직선ㅇ)
            if (sy != ey || (sy == ey && sx < ex) ) {
                int new_sx = -sx;
                int new_sy = sy;
                int x = Math.abs(new_sx - ex);
                int y = Math.abs(new_sy - ey);
                int temp_val = (x*x) + (y*y);
                min_val = Math.min(temp_val, min_val);
            }
            // 1-4. 우 (일직선x or 일직선ㅇ)
            if (sy != ey || (sy == ey && sx > ex) ) {
                int new_sx = 2*m - sx;
                int new_sy = sy;
                int x = Math.abs(new_sx - ex);
                int y = Math.abs(new_sy - ey);
                int temp_val = (x*x) + (y*y);
                min_val = Math.min(temp_val, min_val);
            }
            
            // 5. 배열에 추가
            answer[idx] = min_val;
            
            // 6. 다음으로 전환
            idx++;
        }
        
        return answer;
    }
}