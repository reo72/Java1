package p312;

import java.util.Scanner;

import model.Sales;

public class Practice312 {
	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.print("社員ID　　　＞　");
			int id = sc.nextInt();
			System.out.print("社員名　　　＞　");
			String name = sc.next();
			System.out.print("担当地域名　＞　");
			String area = sc.next();

			Sales sales = new Sales();
			sales.setId(id);
			sales.setName(name);
			sales.setArea(area);
			sales.displaySales();
		} catch (Exception e) {
			System.out.println("エラーが発生しました！");
		}
	}
}
