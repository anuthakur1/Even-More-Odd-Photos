/*
ID: anuthakur
LANG: JAVA
TASK: Even More Odd Photos
*/
//package test;
import java.util.Scanner;

public class EvenMoreOddPhotos {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		int even = 0, odd = 0;
		
		for (int i = 0; i < N; i++) {
			int temp = 0;
			if (in.hasNextInt()) {
				temp = in.nextInt();
			}
			if (temp % 2 == 0) {
				even++;
			}
			else {
				odd++;
			}
		}
		
		int max = 0;
		if (even > odd) {
			max = (2*odd)+1;
		}
		else if (even == odd) {
			max = 2*odd;
		}
		else if (even < odd) {
			if ((odd-even)%3 == 0) {
				max = (2*even) + 2*((odd-even)/3);
			}
			else if ((odd-even)%3 == 1) {
				if (odd-even == 1) {
					max = 2*(even-1)+1;
				}
				else if (odd-even > 1) {
					max = 2*even + 2*((odd-even-4)/3)+1;
				}
			}
			else if ((odd-even)%3 == 2) {
				max = 2*even + 2*((odd-even)/3)+1;
			}
		}
		
		System.out.println(max);

	}

}
