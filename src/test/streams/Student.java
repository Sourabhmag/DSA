package test.streams;

import java.util.List;

public class Student {
	String name;
	int score;
	List<String> subjects;

	// Constructor and getters omitted for brevity but required in a real class
	public Student(String name, int score, List<String> subjects) {
		this.name = name;
		this.score = score;
		this.subjects = subjects;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + ", subjects=" + subjects + "]";
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	public List<String> getSubjects() {
		return subjects;
	}
}
