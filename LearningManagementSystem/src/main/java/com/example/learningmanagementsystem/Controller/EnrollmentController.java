package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Content;
import com.example.learningmanagementsystem.Model.Enrollment;
import com.example.learningmanagementsystem.Service.ContentService;
import com.example.learningmanagementsystem.Service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/enrollment")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/add")
    public ResponseEntity<?> addEnrollment(@RequestBody @Valid Enrollment enrollment, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        enrollmentService.addEnrollment(enrollment);

        return ResponseEntity.status(200).body(new ApiResponse("Enrollment successfully added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getEnrollment(){
        return ResponseEntity.status(200).body(enrollmentService.getEnrollment());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEnrollment(@PathVariable @Valid String id ,@RequestBody Enrollment enrollment,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean idIsFound = enrollmentService.updateEnrollment(id,enrollment);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEnrollment(@PathVariable String id){

        boolean idIsFound = enrollmentService.deleteEnrollment(id);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //1
    @PutMapping("/approve/{courseId}")
    public ResponseEntity<?> approveCourse(@PathVariable String courseId) {
        boolean idIsFound = enrollmentService.approveCourse(courseId);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment approved successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }

    //2
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getByStudentId(@PathVariable String studentId) {
        return ResponseEntity.status(200).body(enrollmentService.getByStudentId(studentId));
    }

    //3
    @GetMapping("/by-date/{date}")
    public ResponseEntity<?> getByEnrollDate(@PathVariable String date) {
        return ResponseEntity.status(200).body(enrollmentService.getByEnrollDate(date));
    }

    //4
    @GetMapping("/is-enrolled/{studentId}/{courseId}")
    public ResponseEntity<?> isStudentEnrolled(@PathVariable String studentId, @PathVariable String courseId) {

        boolean x = enrollmentService.isStudentEnrolled(studentId, courseId);

        if(x){
            return ResponseEntity.status(200).body(true);
        }

        return ResponseEntity.status(404).body(false);
    }
}
