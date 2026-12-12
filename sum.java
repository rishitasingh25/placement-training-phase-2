package day3;

import java.util.HashSet;

public class sum {

	public static void main(String[] args) {
		int[] arr = {2,4,6,8,10};
		int sum= 0;
		for(int num:arr) {
			sum += num;
			System.out.println(sum + " ");
		}
		HashSet<Integer> set = new HashSet<>();
		int ssum = 0;
		for(int num:arr) {
			set.add(num);
			ssum += num;
		}
		System.out.println(set);
	}

}
