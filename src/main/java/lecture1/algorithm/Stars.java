package lecture1.algorithm;

import java.util.Scanner;

public class Stars {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		while (true) {
			System.out.print("1～5の数字を入力してください:");
			num = scan.nextInt();

			if ((num >= 1) && (num <= 5)) {
				break;
			} else {
				System.err.println("数字は1～5で入力してください!");
			}
		}

		showStars(num);

		scan.close();

	}

	static void showStars(int num) {
		for (int i = 0; i < num; i++) {
			System.out.print("★");
		}
		for (int i = 0; i < (5 - num); i++) {
			System.out.print("☆");
		}
	}

}
