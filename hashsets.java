package day3;
import java.util.*;
public class hashsets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer> set = new HashSet<>();
		Arrays.asList(101,204,320,450,875);
		System.out.println(set.contains(875));
		System.out.println(set);
		
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(2);
		
		System.out.println("Hashset size is " + set.size());
		System.out.println("the elements in set are "+ set);
	}

}
