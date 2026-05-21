package rikkei.edu.ex04.service;

import org.springframework.stereotype.Service;
import rikkei.edu.ex04.exception.ResourceNotFoundException;

@Service
public class CourseService {

    public String getCourseById(Long id) {

        boolean courseExists = false;

        if (!courseExists) {
            throw new ResourceNotFoundException("Course with id " + id + " not found");
        }

        return "Spring Boot Course";
    }
}