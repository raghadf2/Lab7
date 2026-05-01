package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Teacher;
import com.example.learningmanagementsystem.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        teacherService.addTeacher(teacher);

        return ResponseEntity.status(200).body(new ApiResponse("Teacher successfully added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getTeachers(){
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable @Valid String id ,@RequestBody Teacher teacher,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean idIsFound = teacherService.updateTeacher(id,teacher);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){

        boolean idIsFound = teacherService.deleteTeacher(id);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //1
    @GetMapping("/update-salary")
    public ResponseEntity<?> salaryIncrease(){

        boolean result = teacherService.salaryIncrease();

        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Salary successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("No teacher met the condition"));
    }

    //2
    @GetMapping("/take-break")
    public ResponseEntity<?> takeBreak(){

        boolean result = teacherService.takeBreak();

        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Teachers updated for break successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("No teacher met the condition"));
    }

    //3
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id){

        Teacher teacher = teacherService.getTeacherById(id);

        if(teacher!=null){
            return ResponseEntity.status(200).body(teacher);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Id not found"));

    }

    //4
    @GetMapping("/count-by-course/{courseId}")
    public ResponseEntity<?> countTeachersByCourseId(@PathVariable String courseId){

        return ResponseEntity.status(200).body(teacherService.countTeachersByCourseId(courseId));

    }
}
