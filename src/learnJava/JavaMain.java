package learnJava;

import java.util.Arrays;


public class JavaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaMain jm = new JavaMain();

		int[] a = { 1, 5 };
		 int[] b = { 7, 4 };
		System.out.println(Arrays.toString(jm.orderArray(jm.addTwoArray(a,b))));
	
		System.out.println(jm.findMedianInArray(jm.orderArray(jm.addTwoArray(a,b))));
		
	
	}

	private double findMedianInArray(int[] orderArray) {
		// TODO Auto-generated method stub
		double median;
		if (orderArray.length % 2 == 0) {
		    // Even number of elements — take average of middle two
		    median = (orderArray[orderArray.length/2 - 1] + orderArray[orderArray.length/2]) / 2.0;
		} else {
		    // Odd number of elements — take the middle one
		    median = orderArray[orderArray.length/2];
		}

		return median;
	}

	private int[] orderArray(int[] twoArray) {
		// TODO Auto-generated method stub

		// selected sort
		for (int i = 0; i < twoArray.length - 1; i++) {
			for (int j = i + 1; j < twoArray.length; j++) {
				if (twoArray[i] > twoArray[j]) {
					
					int temp = twoArray[i];
					twoArray[i] = twoArray[j];
					twoArray[j] = temp;
					
				}
			}
		}

		// bubble sort
		for (int i = 0; i < twoArray.length - 1; i++) {
			for (int j = 0; j < twoArray.length - i - 1; j++) {
				if (twoArray[j] > twoArray[j + 1]) {
					
					int temp = twoArray[j];
					twoArray[j] = twoArray[j + 1];
					twoArray[j + 1] = temp;
					
				}
			}
		}

		return twoArray;

	}

	private int[] addTwoArray(int[] a,int[] b) {
		// TODO Auto-generated method stub


		int[] ab = new int[a.length + b.length];

		for (int i = 0; i < a.length; i++) {
			ab[i] = a[i];
		}

		for (int j = 0; j < b.length; j++) {
			ab[j + a.length] = b[j];
		}

		System.out.println(Arrays.toString(ab));
		return ab;

	}
	
	
	

}
