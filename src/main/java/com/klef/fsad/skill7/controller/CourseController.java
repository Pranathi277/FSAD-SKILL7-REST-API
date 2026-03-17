package com.klef.fsad.skill7.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.klef.fsad.skill7.model.Course;
import com.klef.fsad.skill7.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController
{
    @Autowired
    private CourseService service;

    // CREATE
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course c)
    {
        service.addCourse(c);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Course added successfully");
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses()
    {
        return ResponseEntity.ok(service.getAllCourses());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id)
    {
        Course c = service.getCourseById(id);

        if(c == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course not found");

        return ResponseEntity.ok(c);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                          @RequestBody Course c)
    {
        Course updated = service.updateCourse(id, c);

        if(updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course not found");

        return ResponseEntity.ok("Course updated successfully");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id)
    {
        boolean deleted = service.deleteCourse(id);

        if(!deleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course not found");

        return ResponseEntity.ok("Course deleted successfully");
    }

    // SEARCH
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title)
    {
        List<Course> list = service.searchByTitle(title);

        if(list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No courses found");

        return ResponseEntity.ok(list);
    }
}