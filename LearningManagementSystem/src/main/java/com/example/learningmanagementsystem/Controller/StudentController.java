package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Student;
import com.example.learningmanagementsystem.Model.Teacher;
import com.example.learningmanagementsystem.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        studentService.addStudent(student);

        return ResponseEntity.status(200).body(new ApiResponse("Student successfully added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable @Valid String id ,@RequestBody Student student,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean idIsFound = studentService.updateStudent(id,student);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Student successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){

        boolean idIsFound = studentService.deleteStudent(id);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Student successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //1
    @GetMapping("/above-gpa/{gpa}")
    public ResponseEntity<?> getStudentsAboveGpa(@PathVariable double gpa) {
        return ResponseEntity.status(200).body(studentService.getStudentsAboveGpa(gpa));
    }

    //2
    @PutMapping("/assign-bonus")
    public ResponseEntity<?> assignBonus() {

        boolean x = studentService.assignBonus();

        if (x) {
            return ResponseEntity.status(200).body("Bonus assigned successfully");
        }

        return ResponseEntity.status(400).body(new ApiResponse("No students updated"));
    }

    //3
    @GetMapping("/by-course/{courseId}")
    public ResponseEntity<?> getStudentsByCourseId(@PathVariable String courseId) {
        return ResponseEntity.status(200).body(studentService.getStudentsByCourseId(courseId));
    }

    //4
    @DeleteMapping("/below-gpa/{gpa}")
    public ResponseEntity<?> deleteStudentsBelowGpa(@PathVariable double gpa) {

        boolean x = studentService.deleteStudentsBelowGpa(gpa);

        if (x) {
            return ResponseEntity.status(200).body("Students deleted successfully");
        }

        return ResponseEntity.status(400).body(new ApiResponse("No students deleted"));
    }
}
