package pro.austincook.learn_spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import pro.austincook.learn_spring_security.model.Student;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private final List<Student> students = new ArrayList<>(List.of(
            new Student(1, "student1", 70),
            new Student(2, "student2", 80),
            new Student(3, "student3", 90)
    ));

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @PostMapping("/student")
    public Student postStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }
}
