package security.demo.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer studentId;
	private String StudentName;
	private Integer studentAge;
	private String studentGender;
	
	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public Integer getStudentAge() {
		return studentAge;
	}
	public void setStudentAge(Integer studentAge) {
		this.studentAge = studentAge;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	
	public String getStudentGender() {
		return studentGender;
	}
	public void setStudentGender(String studentGender) {
		this.studentGender = studentGender;
	}
	@Override
	public int hashCode() {
		return Objects.hash(StudentName, studentAge, studentGender, studentId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(StudentName, other.StudentName) && Objects.equals(studentAge, other.studentAge)
				&& Objects.equals(studentGender, other.studentGender) && Objects.equals(studentId, other.studentId);
	}
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", StudentName=" + StudentName + ", studentAge=" + studentAge
				+ ", studentGender=" + studentGender + "]";
	}
	public Student(Integer studentId, String studentName, Integer studentAge, String studentGender) {
		super();
		this.studentId = studentId;
		StudentName = studentName;
		this.studentAge = studentAge;
		this.studentGender = studentGender;
	}
	public Student() {
		super();
	}
	
	
	
	
	

}
