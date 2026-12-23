class Solution {
    public int[] solution(String[] keymap, String[] targets) {
        int N = targets.length;
        int[] answer = new int[N];
        
        int idx = 0;
        while (idx < N) {
            String cur_target = targets[idx];
            for (int i = 0; i < cur_target.length(); i++) {
                char target_ch = cur_target.charAt(i);
                int temp_min_cnt = Integer.MAX_VALUE;
                for (int j = 0; j < keymap.length; j++) {
                    String cur_keymap = keymap[j];
                    for (int k = 0; k < cur_keymap.length(); k++) {
                        char keymap_ch = cur_keymap.charAt(k);
                        if (target_ch == keymap_ch) {
                            temp_min_cnt = Math.min(k+1, temp_min_cnt);
                            break;
                        }
                    }
                }
                if (temp_min_cnt == Integer.MAX_VALUE) {
                    answer[idx] = -1;
                    break;
                }
                answer[idx] += temp_min_cnt;
            }
            idx++;
        }
        
        return answer;
    }
}