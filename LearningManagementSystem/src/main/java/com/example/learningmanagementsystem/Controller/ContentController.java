package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Content;
import com.example.learningmanagementsystem.Model.Course;
import com.example.learningmanagementsystem.Service.ContentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/content")
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;

    @PostMapping("/add")
    public ResponseEntity<?> addContent(@RequestBody @Valid Content content, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        contentService.addContent(content);

        return ResponseEntity.status(200).body(new ApiResponse("Content successfully added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getContent(){
        return ResponseEntity.status(200).body(contentService.getContent());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateContent(@PathVariable @Valid String id ,@RequestBody Content content,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean idIsFound = contentService.updateContent(id,content);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Content successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteContent(@PathVariable String id){

        boolean idIsFound = contentService.deleteContent(id);

        if(idIsFound){
            return ResponseEntity.status(200).body(new ApiResponse("Content successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    //1
    @GetMapping("/type/{type}")
    public ResponseEntity<?> getByType(@PathVariable String type) {
        return ResponseEntity.status(200).body(contentService.getByType(type));
    }

    //2
    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getByCourseId(@PathVariable String courseId) {
        return ResponseEntity.status(200).body(contentService.getByCourseId(courseId));
    }

    //3
    @PutMapping("/update-title/{id}/{title}")
    public ResponseEntity<?> updateTitle(@PathVariable String id,@PathVariable String title) {
        boolean x = contentService.updateTitle(id, title);

        if (x) {
            return ResponseEntity.status(200).body(new ApiResponse("Content title updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Content ID not found"));
    }

    //4
    @DeleteMapping("/type/{type}")
    public ResponseEntity<?> deleteByType(@PathVariable String type) {
        boolean x = contentService.deleteByType(type);

        if(x){
            return ResponseEntity.status(200).body(new ApiResponse("Contents deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }
}
