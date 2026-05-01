package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teachers = new ArrayList<>();

    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public ArrayList<Teacher> getTeachers(){
        return teachers;
    }

    public boolean updateTeacher(String id ,Teacher teacher){

        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getId().equals(id)){
                teachers.set(i,teacher);
                return true;
            }
        }

        return false;
    }

    public boolean deleteTeacher(String id){

        for(int i = 0;i<teachers.size();i++){
            if(teachers.get(i).getId().equals(id)){
                teachers.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean salaryIncrease() {

        boolean updated = false;

        for(Teacher t : teachers){

            int courseCount = t.getCourseIds().size();
            double newSalary = t.getSalary() + (courseCount * 1000);

            t.setSalary(newSalary);
            updated = true;
        }

        return updated;
    }

    public boolean takeBreak(){

        boolean updated = false;

        for(Teacher t : teachers){

            int studentCount = t.getStudentIds().size();
            if(studentCount >= 30){
                t.setTakeBreak(true);
                updated = true;
            }
        }

        return updated;
    }

    public Teacher getTeacherById(String id){

        for(int i =0;i<teachers.size();i++){
            if(teachers.get(i).getId().equals(id)){
                return teachers.get(i);
            }
        }

        return null;
    }

    public int countTeachersByCourseId(String courseId) {

        int count = 0;

        for (Teacher t : teachers) {

            if (t.getCourseIds().contains(courseId)) {
                count++;
            }
        }

        return count;
    }

}
