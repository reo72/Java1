package q1032;

public class Person {
	String name;
	int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public Person(String name) {
		this(name, 20);
	}

	void showInfo() {
		System.out.println("氏名：" + name);
		System.out.println("年齢：" + age);
	}
}
