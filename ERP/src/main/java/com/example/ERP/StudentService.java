package com.example.ERP;

import java.util.List;

public interface StudentService {
    Student getStudentById(Integer id);
//    List<Course> getEnrolledCourses(Integer id);
    List<Course> getCompletedCourses(Integer id);
    List<Course> getCoursesBySemester(Integer id, Integer sem);
    Double calculateCGPA(Integer id);
    Course getParticularCourse(Integer id, Long courseId);
}
