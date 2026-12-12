package day3;
import java.util.*;
public class stringbuilder {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("SRM");
		sb.append("chennai");
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
		sb.reverse();
		sb.replace(1, 2, "whatever");
		System.out.println(sb);
		sb.delete(2, 4);
		System.out.println(sb);
		sb.insert(5, 'A');
		System.out.println(sb);
	}

}
