package day3;
import java.util.*;

public class consecutive_seq {

	public static void main(String[] args) {
		int[] nums = {1,2,1,3,2,4};
		Set<Integer> set = new HashSet<>();
		for(int num:nums) {
			set.add(num);}
		System.out.println(set);
		
	}

}
