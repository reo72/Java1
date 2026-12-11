package q1031;

public class Practice1031 {
	public static void main(String[] args) {
		Person p = new Person("田中");
		Student s = new Student("佐藤", 19, "S001");

		p.showInfo();
		System.out.println();
		s.showInfo();
		s.showStudentId();
	}
}
