package kadai11;

import java.util.Scanner;

/**
 * 問2：数当てゲーム
 * コンピュータが生成した1～100の整数をユーザが当てるクラス
 */
public class NumberGuess {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 1. 1～100の整数をランダムに1つ生成する
		//    Math.random()は0以上1未満なので、100倍して整数にキャストし1を足す
		int answer = (int) (Math.random() * 100) + 1;

		int guess;     // ユーザが予想した数
		int count = 0; // 入力回数

		System.out.println("1から100までの数を当ててください。");

		// 2. 正解するまで入力を繰り返す（do-while）
		do {
			System.out.println();
			System.out.print("予想した数：");
			String input = sc.nextLine();       // 文字列として受け取る
			guess = Integer.parseInt(input);    // Integerのクラスメソッドでint型に変換
			count++;

			// 3. 正解の数が入力した数より大きいか小さいかを表示する
			if (guess > answer) {
				System.out.println("もっと小さい数です。");
			} else if (guess < answer) {
				System.out.println("もっと大きい数です。");
			} else {
				System.out.println("正解です！");
			}

			// 4. 不正解で、差の絶対値が10以下なら「正解に近いです」と表示する
			if (guess != answer && Math.abs(answer - guess) <= 10) {
				System.out.println("正解に近いです。");
			}
		} while (guess != answer);

		// 5. 入力回数と、正解を10進数・2進数で表示する
		System.out.println();
		System.out.println("入力回数：" + count);
		System.out.println("正解（10進数）：" + answer);
		System.out.println("正解（2進数）：" + Integer.toBinaryString(answer));

		sc.close();
	}
}
