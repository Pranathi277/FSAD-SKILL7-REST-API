package com.klef.fsad.skill7.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.klef.fsad.skill7.model.Course;

@Service
public class CourseService
{
    private List<Course> courseList = new ArrayList<>();

    // CREATE
    public Course addCourse(Course c)
    {
        courseList.add(c);
        return c;
    }

    // READ ALL
    public List<Course> getAllCourses()
    {
        return courseList;
    }

    // READ BY ID
    public Course getCourseById(int id)
    {
        return courseList.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    public Course updateCourse(int id, Course updated)
    {
        for(Course c : courseList)
        {
            if(c.getCourseId() == id)
            {
                c.setTitle(updated.getTitle());
                c.setDuration(updated.getDuration());
                c.setFee(updated.getFee());
                return c;
            }
        }
        return null;
    }

    // DELETE
    public boolean deleteCourse(int id)
    {
        return courseList.removeIf(c -> c.getCourseId() == id);
    }

    // SEARCH
    public List<Course> searchByTitle(String title)
    {
        List<Course> result = new ArrayList<>();
        for(Course c : courseList)
        {
            if(c.getTitle().toLowerCase().contains(title.toLowerCase()))
                result.add(c);
        }
        return result;
    }
}