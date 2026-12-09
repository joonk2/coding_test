class Solution {
    public long solution(int[] weights) {
        long answer = 0;
        
        // 1. cnt 배열
        int[] cnt = new int[1001];
        for (int w : weights) {
            cnt[w]++;
        }
        
        // 2. 중복x (조합)
        for (int i = 100; i < 1001; i++) {
            
            // 2-1. 만약 아무것도 없으면 skip
            if (cnt[i] == 0) continue;
            
            // 2-2. 같은거 2개 이상이면 조합
            if (cnt[i] >= 2) {
                answer +=  ( (long) cnt[i] * (cnt[i]-1) ) / 2;
            }
            
            // 3. 다른 것
            for (int j = i+1; j < 1001; j++) {
                
                // 3-1. 비었으면 continue;
                if (cnt[j] == 0) continue;
                
                // 3-2. 비지 않았으면 (i가 항상 j보다 작음)
                if (i*3 == j*2 || i*4 == j*2 || i*4 == j*3) {
                    answer += (long) cnt[i] * cnt[j];
                }
            }
        }
        
        return answer;
    }
}