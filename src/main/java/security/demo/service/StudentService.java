package security.demo.service;

import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import security.demo.dto.StudentDto;
import security.demo.entity.Student;
import security.demo.repository.StudentRepository;

@Service
public class StudentService {
	
	private final StudentRepository studentRepo;
	
	public StudentService(StudentRepository studentRepo) {
		this.studentRepo = studentRepo;
	}

	public StudentDto getStudentDetails(Integer studentId) throws Exception {
		// TODO Auto-generated method stub
		Optional<Student> studentExist = studentRepo.findById(studentId);
		
		if(!studentExist.isPresent()) throw new Exception("Student not Found");
		
		Student student = studentExist.get();
		StudentDto studentDto = new StudentDto();
		studentDto.setStudentId(student.getStudentId());
		studentDto.setStudentName(student.getStudentName());
		studentDto.setStudentGender(student.getStudentGender());
		studentDto.setStudentAge(student.getStudentAge());
		return studentDto;
	}

	public String addStudentDetails(StudentDto studentDto) throws Exception {
		// TODO Auto-generated method stub
		Optional<Student> studentExist = studentRepo.findByStudentName(studentDto.getStudentName());
		
		if(studentExist.isPresent()) throw new Exception("Student Already Exist");
		
		Student student = new Student();
		student.setStudentName(studentDto.getStudentName());
		student.setStudentAge(studentDto.getStudentAge());
		student.setStudentGender(studentDto.getStudentGender());
		
		studentRepo.save(student);
		return "Student with name " + studentDto.getStudentName() + " added Successfully";
	}
	
	

}
