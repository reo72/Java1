package kadai11;

import java.util.Scanner;

/**
 * 問1：MathクラスとIntegerクラスを使い、
 * 2つの整数の最大値・最小値・差の絶対値を表示するクラス
 */
public class MathInteger {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 1. 2つの整数を文字列(String)として受け取る
		System.out.print("1つ目の整数：");
		String str1 = sc.nextLine();
		System.out.print("2つ目の整数：");
		String str2 = sc.nextLine();

		// 2. Integerクラスのメソッドでint型に変換する
		int num1 = Integer.parseInt(str1);
		int num2 = Integer.parseInt(str2);

		// 3. Mathクラスのメソッドで最大値・最小値・差の絶対値を求めて表示する
		System.out.println("最大値：" + Math.max(num1, num2));
		System.out.println("最小値：" + Math.min(num1, num2));
		System.out.println("差の絶対値：" + Math.abs(num1 - num2));

		sc.close();
	}
}
