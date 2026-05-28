package btvn.ex4.controller;

import btvn.ex4.model.Student;
import btvn.ex4.service.StudentService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    StudentController.class
            );

    private final StudentService studentService;

    public StudentController(
            StudentService studentService
    ) {
        this.studentService = studentService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Student>>
    getAllStudents() {

        logger.info(
                "GET request: /api/students"
        );

        return ResponseEntity.ok(
                studentService.getAllStudents()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student>
    getStudentById(
            @PathVariable Long id
    ) {

        logger.info(
                "GET request: /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.getStudentById(id)
        );
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Student>
    addStudent(
            @RequestBody Student student
    ) {

        logger.info(
                "POST request: /api/students"
        );

        return new ResponseEntity<>(
                studentService.addStudent(student),
                HttpStatus.CREATED
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Student>
    updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        logger.info(
                "PUT request: /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.updateStudent(
                        id,
                        student
                )
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteStudent(
            @PathVariable Long id
    ) {

        logger.info(
                "DELETE request: /api/students/{}",
                id
        );

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}