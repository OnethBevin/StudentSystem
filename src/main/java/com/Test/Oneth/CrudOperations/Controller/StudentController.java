package com.Test.Oneth.CrudOperations.Controller;

import com.Test.Oneth.CrudOperations.Service.StudentService;
import com.Test.Oneth.CrudOperations.src.StudentRequest;
import com.Test.Oneth.CrudOperations.src.StudentResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService service){
        this.studentService=service;
    }

//    To transfer Data Use dto request object
//    To get data We user dto response Object

    @GetMapping("/getStudent")
    public List<StudentResponse> getAllStudent(){
        return this.studentService.getAllItems();
    }

    @GetMapping("/getStudents/{id}")
    public StudentResponse getStudentById(@PathVariable int id){
        return this.studentService.getItemById(id);
    }

    @PostMapping("/addStudent")
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentRequest studentRequest){
        StudentResponse saved = studentService.addItem(studentRequest);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable int id , @Valid @RequestBody StudentRequest studentRequest){
        StudentResponse update =  studentService.updateById(id, studentRequest);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id){
        studentService.deleteItemById(id);
        return ResponseEntity.noContent().build();
    }
}
