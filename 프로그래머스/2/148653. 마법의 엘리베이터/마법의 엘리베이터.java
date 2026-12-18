class Solution {
    public int solution(int storey) {
        int answer = 0;
        
        int location = 1;
        while (true) {
            if (storey == 0) break;
            
            int remainder = storey % 10;
            
            
            if (remainder > 5) {
                storey += 10 - remainder;
                answer += 10 - remainder;
            }
            else if (remainder < 5) {
                storey -= remainder;
                answer += remainder;
            }
            else if (remainder == 5) {
                int next = (storey / 10) % 10;
                if (next >= 5) {
                    storey += remainder;
                    answer += remainder;
                }
                else if (next < 5) {
                    storey -= remainder;
                    answer += remainder;
                }
            }
            
            storey /= 10;
        } 
        
        return answer;
    }
}