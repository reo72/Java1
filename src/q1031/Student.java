package q1031;

public class Student extends Person {
	String studentId;

	public Student(String name, int age, String studentId) {
		super(name, age);
		this.studentId = studentId;
	}

	void showStudentId() {
		System.out.println("学生番号：" + studentId);
	}
}
