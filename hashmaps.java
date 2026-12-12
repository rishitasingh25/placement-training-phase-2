package day3;

import java.util.Map;
import java.util.HashMap;
public class hashmaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1,2,2,1,3,1};
		Map<Integer, Integer> map = new HashMap<>();
		for(int num:nums) {
			if (map.containsKey(num)) {
				map.put(num, map.get(num)+2);
			}else {
				map.put(num, 1);
			}
		}
		System.out.println(map);

	}

}
