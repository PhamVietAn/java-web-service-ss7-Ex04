package rikkei.edu.ex04.controller;


import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex04.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public String getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
}