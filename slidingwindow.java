package day2;

public class slidingwindow {
//errors
	public static void main(String[] args) {
		int[] arr = {1, 2,3, 4, 5, 6, 8, 9};
		int target = 15;
		int sum=0;
		int k = 3;
		int i =0;
		for(i=0;i<arr.length;i++) {
			sum +=arr[i];
		if(i>k-1||i==k-1){
			if(target==sum) {
				System.out.println("FOUND!");
			}
			sum = arr[i-k+1];
		}}
	}
}
