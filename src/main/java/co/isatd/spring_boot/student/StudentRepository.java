package co.isatd.spring_boot.student;


import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// meaning it work with database
@Repository
public class StudentRepository {
    // initialize some value for our repository
    private final static ArrayList<Student> students = new ArrayList<>(){{

        add(new Student(1001, "kanhchana", "female"));
        add(new Student(1002, "kaka", "female"));
        add(new Student(1003, "koko", "male"));
    }};

    public List<Student> getStudents(){
        return students;
    }


}
