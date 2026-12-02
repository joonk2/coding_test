class Solution {
    public long solution(int r1, int r2) {
        long answer = 0;
        
        // 동 서 남 북 r1, r2
        long dir_4 = (r2 - r1 + 1) * 4;
        answer += dir_4;
        
        // 반지름의 제곱
        long R1 = (long) r1 * r1;
        long R2 = (long) r2 * r2;
        
        // 한쪽 4분면만 보면 됨 -> 왜? * 4해주면 되니까
        long x = 1;
        
        // (r2,0) 은 위에서 이미 계산 다했기 때문에 x좌표는 r2-1 까지만 검사
        while (x < r2) {
            // 큰원의 최대 y 좌표 (내림처리) -> r2좌표보다 작아야함
            long max_y = (long) Math.floor(Math.sqrt(R2 - x * x));
            
            // 작은원의 최소 y좌표 : 1 <= r1 이라서 1부터 시작
            long min_y = 1;
            
            // 만약 x가 r1보다 작으면 올림처리를 해서 r1보다 위에 있게하기
            if (x < r1) {
                min_y = (long) Math.ceil(Math.sqrt(R1 - x*x));
            }
            
            // 가산 (1사분면 뿐만 아니라 남은 2,3,4 분면도 같이 계산한다는 의미에서 * 4)
            answer += (max_y - min_y + 1) * 4;
            
            // 다음 x좌표로 전환
            x++;
        }
        
        
        
        return answer;
    }
}