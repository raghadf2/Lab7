package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Course;
import com.example.learningmanagementsystem.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course){
        courses.add(course);
    }

    public ArrayList<Course> getCourses(){
        return courses;
    }

    public boolean updateCourse(String id ,Course course){

        for(int i =0;i<courses.size();i++){
            if(courses.get(i).getId().equals(id)){
                courses.set(i,course);
                return true;
            }
        }

        return false;
    }

    public boolean deleteCourse(String id){

        for(int i = 0;i<courses.size();i++){
            if(courses.get(i).getId().equals(id)){
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Course> getByInstructorId(String instructorId) {

        List<Course> result = new ArrayList<>();

        for (Course c : courses) {
            if (c.getInstructorId().equals(instructorId)) {
                result.add(c);
            }
        }

        return result;
    }

    public boolean deleteShortCourses(int duration) {

        boolean removed = false;

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getDurationInWeeks() < duration) {
                courses.remove(i);
                i--;
                removed = true;
            }
        }

        return removed;
    }

    public boolean updateTitle(String id, String newTitle) {

        for (Course c : courses) {
            if (c.getId().equals(id)) {
                c.setTitle(newTitle);
                return true;
            }
        }

        return false;
    }

    public List<Course> getCoursesLongerThan(int duration) {

        List<Course> result = new ArrayList<>();

        for (Course c : courses) {
            if (c.getDurationInWeeks() > duration) {
                result.add(c);
            }
        }

        return result;
    }
}
