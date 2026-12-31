class Solution {
    public int solution(int[][] scores) {
        int answer = 1;
        
        int N = scores.length;
        int start_x = scores[0][0];
        int start_y = scores[0][1];
        
        // 최대동료 평가점수 저장
        // (최대 동료평가점수를 활용해, 근무태도만 확인하면됨)
        int[] max_y = new int[100002];
        for (int i = 0; i < N; i++) {
            int x = scores[i][0];
            int y = scores[i][1];
            max_y[x] = Math.max(max_y[x], y);
        }
        
        // 오른쪽부터 최대동료 누적최댓값 계산
        for (int i = 99999; i >= 0; i--) {
            max_y[i] = Math.max(max_y[i], max_y[i+1]);
        }
        
        // 완호가 인센티브 대상 아니면 탈락
        if (max_y[start_x+1] > start_y) return -1;
        
        // 그외, 다른 사원 검사
        for (int i = 1; i < N; i++) {
            int x = scores[i][0];
            int y = scores[i][1];
            
            // 해당 사원이, 다른사원보다 점수가 낮을때 -> 해당사원 인센티브 제외.
            if (max_y[x+1] > y) continue;
            
            // 완호보다 합계가 높다면, 완호 등수 증가
            if (start_x + start_y < x + y) {
                answer++;
            }
        }
        
        return answer;
    }
}