package com.bai2.coursemanager.controller;

import com.bai2.coursemanager.model.Course;
import com.bai2.coursemanager.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    // Khởi tạo SLF4J Logger cho tầng Controller
    private static final Logger log = LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        // YÊU CẦU: Log INFO khi có request đến
        log.info("[CONTROLLER - INFO] Handling GET request at endpoint: /api/courses");
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        log.info("[CONTROLLER - INFO] Handling GET request at endpoint: /api/courses/{}", id);
        try {
            // Khối xử lý có thể gây ra RuntimeException (CourseNotFoundException)
            return ResponseEntity.ok(courseService.getCourseById(id));
        } catch (RuntimeException e) {
            // YÊU CẦU: Log ERROR trong khối catch
            log.error("[CONTROLLER - ERROR] Exception caught in getCourseById method: {}", e.getMessage());
            throw e; // re-throw để Spring xử lý trả về HTTP Status phù hợp cho client
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        log.info("[CONTROLLER - INFO] Handling POST request at endpoint: /api/courses");
        return new ResponseEntity<>(courseService.createCourse(course), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        log.info("[CONTROLLER - INFO] Handling PUT request at endpoint: /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.updateCourse(id, course));
        } catch (RuntimeException e) {
            log.error("[CONTROLLER - ERROR] Exception caught in updateCourse method: {}", e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        log.info("[CONTROLLER - INFO] Handling DELETE request at endpoint: /api/courses/{}", id);
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            log.error("[CONTROLLER - ERROR] Exception caught in deleteCourse method: {}", e.getMessage());
            throw e;
        }
    }
}
