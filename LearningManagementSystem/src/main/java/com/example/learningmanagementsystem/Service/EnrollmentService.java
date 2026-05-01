package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Content;
import com.example.learningmanagementsystem.Model.Enrollment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentService {

    ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollment enrollment){
        enrollments.add(enrollment);
    }

    public ArrayList<Enrollment> getEnrollment(){
        return enrollments;
    }

    public boolean updateEnrollment(String id ,Enrollment enrollment){

        for(int i =0;i<enrollments.size();i++){
            if(enrollments.get(i).getEnrollmentId().equals(id)){
                enrollments.set(i,enrollment);
                return true;
            }
        }

        return false;
    }

    public boolean deleteEnrollment(String id){

        for(int i = 0;i<enrollments.size();i++){
            if(enrollments.get(i).getEnrollmentId().equals(id)){
                enrollments.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean approveCourse(String courseId) {

        boolean updated = false;

        for (Enrollment e : enrollments) {
            if (e.getCourseId().equals(courseId)) {
                e.setStatus("approved");
                updated = true;
            }
        }

        return updated;
    }

    public List<Enrollment> getByStudentId(String studentId) {

        List<Enrollment> result = new ArrayList<>();

        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)) {
                result.add(e);
            }
        }

        return result;
    }

    public List<Enrollment> getByEnrollDate(String date) {

        List<Enrollment> result = new ArrayList<>();

        for (Enrollment e : enrollments) {
            if (e.getEnrollDate().equals(date)) {
                result.add(e);
            }
        }

        return result;
    }

    public boolean isStudentEnrolled(String studentId, String courseId) {

        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)
                    && e.getCourseId().equals(courseId)) {
                return true;
            }
        }

        return false;
    }
}
