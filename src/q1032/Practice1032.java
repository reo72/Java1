package q1032;

public class Practice1032 {
	public static void main(String[] args) {
		Person p = new Person("田中", 35);
		Student s1 = new Student("佐藤", 19, "S001", 80);
		Student s2 = new Student("鈴木", 20, "S002");
		s2.setScore(90);

		p.showInfo();
		System.out.println();
		s1.showInfo();
		System.out.println();
		s2.showInfo();
	}
}
