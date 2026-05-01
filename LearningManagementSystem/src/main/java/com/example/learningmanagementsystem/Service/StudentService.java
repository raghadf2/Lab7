package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Student;
import com.example.learningmanagementsystem.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }

    public ArrayList<Student> getStudents(){
        return students;
    }

    public boolean updateStudent(String id ,Student student){

        for(int i =0;i<students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,student);
                return true;
            }
        }

        return false;
    }

    public boolean deleteStudent(String id){

        for(int i = 0;i<students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Student> getStudentsAboveGpa(double gpa) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getGpa() > gpa) {
                result.add(s);
            }
        }

        return result;
    }

    public boolean assignBonus() {

        boolean updated = false;

        for (Student s : students) {
            if (s.getGpa() >= 4.5) {
                s.setBonus(true);
                updated = true;
            }
        }

        return updated;
    }

    public List<Student> getStudentsByCourseId(String courseId) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getCourses().contains(courseId)) {
                result.add(s);
            }
        }

        return result;
    }

    public boolean deleteStudentsBelowGpa(double gpa) {

        boolean removed = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getGpa() < gpa) {
                students.remove(i);
                i--;
                removed = true;
            }
        }

        return removed;
    }
}
