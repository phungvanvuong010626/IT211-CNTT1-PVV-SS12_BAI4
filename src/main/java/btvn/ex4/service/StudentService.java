package btvn.ex4.service;

import btvn.ex4.exception.StudentNotFoundException;
import btvn.ex4.model.Student;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    private final List<Student> students =
            new ArrayList<>();

    private Long currentId = 1L;

    // GET ALL
    public List<Student> getAllStudents() {
        return students;
    }

    // GET BY ID
    public Student getStudentById(Long id) {

        return students.stream()
                .filter(student ->
                        student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {

                    logger.warn(
                            "Không tìm thấy student với id = {}",
                            id
                    );

                    return new StudentNotFoundException(
                            "Student not found with id = " + id
                    );
                });
    }

    // CREATE
    public Student addStudent(Student student) {

        student.setId(currentId++);

        students.add(student);

        return student;
    }

    // UPDATE
    public Student updateStudent(
            Long id,
            Student updatedStudent
    ) {

        Student existingStudent =
                getStudentById(id);

        existingStudent.setStudentCode(
                updatedStudent.getStudentCode()
        );

        existingStudent.setFullName(
                updatedStudent.getFullName()
        );

        existingStudent.setMajor(
                updatedStudent.getMajor()
        );

        existingStudent.setGpa(
                updatedStudent.getGpa()
        );

        return existingStudent;
    }

    // DELETE
    public void deleteStudent(Long id) {

        Student student =
                getStudentById(id);

        students.remove(student);
    }
}