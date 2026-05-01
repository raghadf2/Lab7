package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Content;
import com.example.learningmanagementsystem.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContentService {

    ArrayList<Content> contents = new ArrayList<>();

    public void addContent(Content content){
        contents.add(content);
    }

    public ArrayList<Content> getContent(){
        return contents;
    }

    public boolean updateContent(String id ,Content content){

        for(int i =0;i<contents.size();i++){
            if(contents.get(i).getContentId().equals(id)){
                contents.set(i,content);
                return true;
            }
        }

        return false;
    }

    public boolean deleteContent(String id){

        for(int i = 0;i<contents.size();i++){
            if(contents.get(i).getContentId().equals(id)){
                contents.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Content> getByType(String type) {

        List<Content> result = new ArrayList<>();

        for (Content c : contents) {
            if (c.getType().equalsIgnoreCase(type)) {
                result.add(c);
            }
        }

        return result;
    }

    public List<Content> getByCourseId(String courseId) {

        List<Content> result = new ArrayList<>();

        for (Content c : contents) {
            if (c.getCourseId().equals(courseId)) {
                result.add(c);
            }
        }

        return result;
    }

    public boolean updateTitle(String id, String newTitle) {

        for (Content c : contents) {
            if (c.getContentId().equals(id)) {
                c.setTitle(newTitle);
                return true;
            }
        }

        return false;
    }

    public boolean deleteByType(String type) {

        boolean removed = false;

        for (int i = 0; i < contents.size(); i++) {
            if (contents.get(i).getType().equalsIgnoreCase(type)) {
                contents.remove(i);
                i--;
                removed = true;
            }
        }

        return removed;
    }
}
