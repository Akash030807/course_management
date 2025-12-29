package com.coursecrud.app.service;

import com.coursecrud.app.entity.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(Course course);
    List<Course> getAllCourses();
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
}
