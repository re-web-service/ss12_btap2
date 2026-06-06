package com.bai2.coursemanager.service;


import com.bai2.coursemanager.exception.CourseNotFoundException;
import com.bai2.coursemanager.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {
    // Khởi tạo SLF4J Logger cho tầng Service
    private static final Logger log = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CourseService() {
        // Khởi tạo dữ liệu mẫu ban đầu
        courses.add(new Course(idGenerator.getAndIncrement(), "Java Web Fullstack", "Rikkei Expert", 144, 15000.0));
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    // YÊU CẦU: Log WARN khi không tìm thấy khóa học
                    log.warn("[SERVICE - WARN] Course not found with ID: {}", id);
                    return new CourseNotFoundException("Course not found with ID: " + id);
                });
    }

    public Course createCourse(Course course) {
        course.setId(idGenerator.getAndIncrement());
        courses.add(course);
        // YÊU CẦU: Log INFO khi tạo mới thành công
        log.info("[SERVICE - INFO] Successfully created new course: {} (ID: {})", course.getCourseName(), course.getId());
        return course;
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = getCourseById(id); // Nếu không thấy, hàm getCourseById sẽ tự log WARN và throw ngoại lệ

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());

        // YÊU CẦU: Log INFO khi cập nhật thành công
        log.info("[SERVICE - INFO] Successfully updated course ID: {}", id);
        return existingCourse;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}
