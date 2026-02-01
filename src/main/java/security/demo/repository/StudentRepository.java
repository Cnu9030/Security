package security.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import security.demo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

	Optional<Student> findByStudentName(String studentName);

}
