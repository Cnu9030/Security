package security.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import security.demo.dto.StudentDto;
import security.demo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

	private final StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	@GetMapping("getStudent/{studentId}")
	public ResponseEntity<StudentDto> getStudentDetails(@PathVariable Integer studentId) throws Exception{
		return new ResponseEntity<StudentDto>(studentService.getStudentDetails(studentId), HttpStatus.OK);
	}
	
	@PostMapping("addStudent")
	public ResponseEntity<String> addStuentDetails(@RequestBody StudentDto studentDto) throws Exception{
		return new ResponseEntity<>(studentService.addStudentDetails(studentDto),HttpStatus.CREATED);
	}
}
