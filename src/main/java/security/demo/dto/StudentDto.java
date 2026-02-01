package security.demo.dto;

import java.util.Objects;

public class StudentDto {
	
	private Integer studentId;
	private String studentName;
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
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public String getStudentGender() {
		return studentGender;
	}
	public void setStudentGender(String studentGender) {
		this.studentGender = studentGender;
	}
	@Override
	public int hashCode() {
		return Objects.hash(studentAge, studentGender, studentId, studentName);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentDto other = (StudentDto) obj;
		return Objects.equals(studentAge, other.studentAge) && Objects.equals(studentGender, other.studentGender)
				&& Objects.equals(studentId, other.studentId) && Objects.equals(studentName, other.studentName);
	}
	@Override
	public String toString() {
		return "StudentDto [studentId=" + studentId + ", studentName=" + studentName + ", studentAge=" + studentAge
				+ ", studentGender=" + studentGender + "]";
	}
	public StudentDto(Integer studentId, String studentName, Integer studentAge, String studentGender) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentAge = studentAge;
		this.studentGender = studentGender;
	}
	public StudentDto() {
		super();
	}
	
	
	
	

}
