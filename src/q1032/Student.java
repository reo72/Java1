package q1032;

public class Student extends Person {
	String studentId;
	int score;

	public Student(String name, int age, String studentId, int score) {
		super(name, age);
		this.studentId = studentId;
		this.score = score;
	}

	public Student(String name, int age, String studentId) {
		this(name, age, studentId, 0);
	}

	void showStudentId() {
		System.out.println("学生番号：" + studentId);
	}

	@Override
	void showInfo() {
		super.showInfo();
		System.out.println("学生番号：" + studentId);
		System.out.println("得点：" + score);
	}

	void setScore(int score) {
		this.score = score;
	}
}
