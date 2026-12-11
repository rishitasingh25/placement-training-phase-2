package day1;

public class doubleloop {

	public static void main(String[] args) {
		int[] arr = {-2,-1,-3,4,-1,2,1,-5,4};
		long mxsum = arr[0];
		for(int i =0; i<arr.length;i++) {
			long sum=0;
			for(int j = i;j<arr.length;j++) {
				sum = sum +arr[j];
				mxsum = Math.max(mxsum, sum);
			}
		}
		System.out.println(mxsum);
	}

}
