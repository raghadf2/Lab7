package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Course;
import com.example.learningmanagementsystem.Model.Student;
import com.example.learningmanagementsystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        courseService.addCourse(course);

        return ResponseEntity.status(200).body(new ApiResponse("Course successfully added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable @Valid String id ,@RequestBody Course course,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean idIsFound = courseService.updateCourse(id,course);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Course successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id){

        boolean idIsFound = courseService.deleteCourse(id);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Course successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //1
    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<?> getByInstructorId(@PathVariable String instructorId) {
        return ResponseEntity.status(200).body(courseService.getByInstructorId(instructorId));
    }

    //2
    @DeleteMapping("/short/{duration}")
    public ResponseEntity<?> deleteShortCourses(@PathVariable int duration) {
        boolean idIsFound = courseService.deleteShortCourses(duration);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Courses deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //3
    @PutMapping("/update-title/{id}/{title}")
    public ResponseEntity<?> updateTitle(@PathVariable String id,@PathVariable String title) {

        boolean x = courseService.updateTitle(id, title);

        if(x){
            return ResponseEntity.status(200).body(new ApiResponse("Course title updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }

    //4
    @GetMapping("/longer-than/{duration}")
    public ResponseEntity<?> getCoursesLongerThan(@PathVariable int duration) {
        return ResponseEntity.status(200).body(courseService.getCoursesLongerThan(duration));
    }
}
