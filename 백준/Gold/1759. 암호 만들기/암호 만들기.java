/*
최악의 연산 (길이 15, 15개중 중복없는 8개 뽑고 반복문으로 추출)
(15 log 15) + (15C8 * 8)
 */

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;

import java.util.Arrays;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String[] LC = br.readLine().split(" ");
		int L = Integer.parseInt(LC[0]);
		int C = Integer.parseInt(LC[1]);
		String[] s_arr = br.readLine().split(" ");
		char[] arr = new char[C];
		for (int i = 0; i < C; i++) {
			arr[i] = s_arr[i].charAt(0);
		}
		
		// 1. 정렬
		Arrays.sort(arr);
		
		// 2. 백트랙킹
		for (int i = 0; i < C; i++) {
			String res = "";
			res += arr[i];
			int idx = i;
			int cnt = 0;
			back_tracking(idx, cnt+1, arr, res, L, C);
		}
	}
	
	// 3. 함수 (백트랙킹)
	static void back_tracking(int cur_idx, int cur_cnt, char[] arr, String cur_res, int L, int C) {
		
		// 3-1. 횟수 도달시
		if (cur_cnt == L) {
			
			// 최소요건 (모음 1개, 자음 2개)
			int vowel = 0;
			int consonant = 0;
			for (int i = 0; i < L; i++) {
				char c = cur_res.charAt(i);
				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') vowel++;
				else consonant++;
			}
			if (vowel >= 1 && consonant >= 2) {
				System.out.println(cur_res);
			}
			return;
		}
		
		
		// 3-2. 가지치기 (현재 남은 문자열들로 필요치 못채우면 -> 떙)
		int remain = C - (cur_idx+1);
		int need = L - cur_cnt;
		if (remain < need) return;
		
		
		
		// 3-3. 횟수 도달 못했다면 (이전에 선택한거 방지를 위해 현재idx + 1)
		for (int i = cur_idx+1; i < C; i++) {
			int new_idx = i;
			
			// 3-3-a. idx 범위 넘으면 skip
			if (new_idx >= C) continue;
			
			// 3-3-b. idx 범위 안넘으면
			String new_res = cur_res;
			new_res += arr[new_idx];
			back_tracking(new_idx, cur_cnt+1, arr, new_res, L, C);
		}
	}
}