package lk.ousl;

import java.util.List;

import org.springframework.stereotype.Service;

import lk.ousl.dto.StudentRequest;
import lk.ousl.model.Student;
import lk.ousl.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents() {
        
        return studentRepository.findAll();
    }

    public Student addStudent(StudentRequest request) {
        
        Student student = new Student(
            request.getName(),
            request.getCourse()
        );

        return studentRepository.save(student);
    }
}
