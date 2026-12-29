import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Arrays;


class Solution {
    public String[] solution(String[][] plans) {
        int N = plans.length;
        String[] answer = new String[N];
        
        // 1. 배열 생성
        Object[][] arr = new Object[N][3];
        for (int i = 0; i < N; i++) {
            String[] s_arr = plans[i];
            String sub = s_arr[0];
            String t = s_arr[1];
            int time = Integer.parseInt(s_arr[2]);
            int h = Integer.parseInt(t.split(":")[0]);
            int m = Integer.parseInt(t.split(":")[1]);
            
            arr[i][0] = sub;
            arr[i][1] = h*60 + m;
            arr[i][2] = time;
        }
        
        
        // 2. 정렬
        Arrays.sort(arr, (a,b) -> {
            return Integer.compare( (int) a[1], (int) b[1] );
        });
        
        for (int i = 0; i < N; i++) {
            String s1 = (String) arr[i][0];
            int i1 = (int) arr[i][1];
            int i2 = (int) arr[i][2];
        }
        
        // 3. q 생성후, 첫값 대입
        Deque<Object[]> q = new ArrayDeque<>();
        String first_sub = (String) arr[0][0];
        int first_m = (int) arr[0][1];
        int first_work_time = (int) arr[0][2];
        q.add(new Object[] {first_sub, first_m, first_work_time});
        
        
        // 4. 확인
        int idx = 0;
        for (int i = 1; i < N; i++) {
            Object[] cur = arr[i];
            String cur_sub = (String) cur[0];
            int cur_m = (int) cur[1];
            int cur_work_time = (int) cur[2];
            
            Object[] prev = q.pollLast();
            String prev_sub = (String) prev[0];
            int prev_m = (int) prev[1];
            int prev_work_time = (int) prev[2];
            int diff = cur_m - prev_m;
            
            // 4-1. 만약 현재 시작시간보다 이전수행시간 + 이전수행시간이 더 크면?
            if (prev_m + prev_work_time > cur_m) {
                diff = cur_m - prev_m;
                q.add(new Object[] {prev_sub, prev_m, prev_work_time - diff});
            }
            // 4-2. 그렇지않고, 이전시작시간 + 이전수행시간 < 현재시작시간 이면?
            else if (prev_m + prev_work_time <= cur_m) {
                answer[idx] = prev_sub;
                idx++;
                
                // 4-3. 비는 시간동안 여분의 시간으로 이전의 남은 과제들 처리
                // ex) 이미 처리한 이전과제의 수행시간 시간을 차감하고 남은시간동안 과제들을 처리할 수 있나 확인
                int remain_time = diff - prev_work_time;
                while (remain_time > 0 && !q.isEmpty()) {
                    Object[] new_prev = q.pollLast();
                    String new_prev_sub = (String) new_prev[0];
                    int new_prev_m = (int) new_prev[1];
                    int new_prev_work_time = (int) new_prev[2];
                    if (remain_time >= new_prev_work_time) {
                        answer[idx] = new_prev_sub;
                        idx++;
                        remain_time -= new_prev_work_time;
                    }
                    else {
                        q.add(new Object[] {new_prev_sub, new_prev_m, new_prev_work_time - remain_time});
                        break;
                    };
                }
            }
            // 4-2. q에 현재 원소 추가
            q.add(new Object[] {cur_sub, cur_m, cur_work_time});
        }
        
        // 5. q에 남은 원소 제거
        while (!q.isEmpty()) {
            Object[] cur = q.pollLast();
            String cur_sub = (String) cur[0];
            answer[idx] = cur_sub;
            idx++;
        }
        
        return answer;
    }
}