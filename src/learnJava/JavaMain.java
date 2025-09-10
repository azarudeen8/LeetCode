package learnJava;

import java.util.Arrays;
import java.util.Map;

public class JavaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaMain jm = new JavaMain();
		/*
		 * int[] a = {1,2}; int[] b = { 7, 4 };
		 * System.out.println(Arrays.toString(jm.orderArray(jm.addTwoArray(a,b))));
		 * System.out.println(jm.findMedianInArray(jm.orderArray(jm.addTwoArray(a,b))));
		 */

		/*
		 * int[] c = {3,4,5,6}; jm.TwoSum(c, 10);
		 */

		/*
		 * int[] aa = { 1, 0, 2, 0, 4, 0, 0, 5, 0, 6 };
		 * 
		 * jm.ArrayseparateZero(aa);
		 */

		/*
		 * String s = "III"; jm.romanToInt(s);
		 */

		// System.out.println(jm.PalindromeNumber(121));
		String[] args1 = { "flower", "flow", "flight" };
		jm.longestCommonPrefix(args1);

	}

	private int romanToInt(String s) {
		// TODO Auto-generated method stub

		Map<Character, Integer> map = Map.of('I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000);

		;

		int result = 0;
		for (int i = 0; i < s.length(); i++) {
			int currt = map.get(s.charAt(i));

			int next = (i == s.length() - 1) ? 0 : map.get(s.charAt(i + 1));

			result += (currt >= next) ? currt : -currt;
			System.out.println(result);

		}

		return 1;

	}

	private void ArrayseparateZero(int[] aa) {
		// TODO Auto-generated method stub

		int n = aa.length;

		for (int j = 0; j < n; j++) {
			for (int i = 0; i < n - 1; i++) {
				if (aa[i] == 0) {
					int temp = aa[i];
					aa[i] = aa[i + 1];
					aa[i + 1] = temp;
				}

			}
		}
		System.out.println(Arrays.toString(aa));
	}

	private boolean PalindromeNumber(int x) {
		// TODO Auto-generated method stub

		String s = String.valueOf(x);

		int n = s.length();

		for (int i = 0; i < n; i++) {
			if (s.charAt(i) != s.charAt(n - 1 - i))
				return false;
		}

		return true;
	}

	private double findMedianInArray(int[] orderArray) {
		// TODO Auto-generated method stub
		double median;
		if (orderArray.length % 2 == 0) {

			median = (orderArray[orderArray.length / 2 - 1] + orderArray[orderArray.length / 2]) / 2.0;
		} else {

			median = orderArray[orderArray.length / 2];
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

	private int[] addTwoArray(int[] a, int[] b) {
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

	private int[] TwoSum(int[] a, int b) {
		// TODO Auto-generated method stub

		System.out.println(Arrays.toString(a) + b);

		for (int i = 0; i < a.length; i++) {
			for (int j = 1 + i; j < a.length; j++) {
				System.out.println(a[i] + " " + a[j]);
				if ((a[i] + a[j]) == b) {
					System.out.println("answer is " + i + " " + j);
					return new int[] { i, j };

				}
			}
		}

		return new int[] {};

	}

	public String longestCommonPrefix(String[] strs) {

		String s = strs[0];;
		for (int i = 0; i < strs.length; i++) {
			
			if (i != 0) {
				int j;
				for (j = 0; j < s.length() && j < strs[i].length(); j++) {

					if(s.charAt(j)!=strs[i].charAt(j)) {
					
						break;

						
					}

				}	
				s = s.substring(0,j);
				if(s.isEmpty()) return "";  
			}
		

		
	}
		System.out.println(s);
		return s;
	}
	}
