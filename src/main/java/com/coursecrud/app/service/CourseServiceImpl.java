package com.coursecrud.app.service;

import com.coursecrud.app.entity.Course;
import com.coursecrud.app.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

    @Override
    public Course addCourse(Course course) {
        return repository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Course existing = repository.findById(id).orElseThrow();
        existing.setCourseCode(course.getCourseCode());
        existing.setCourseName(course.getCourseName());
        return repository.save(existing);
    }

    @Override
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
}
