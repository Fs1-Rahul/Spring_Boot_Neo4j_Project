package com.example.ERP;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
 
    @Autowired
    private StudentRepository studentRepository;
 
    @Override
//    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.name")
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + id + " not found"));
    }
 
//    @Override
//    public List<Course> getEnrolledCourses(Integer id) {
//        return studentRepository.findAllEnrolledCourses();
//    }
 
    @Override
//    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.name")
    public List<Course> getCompletedCourses(Integer id) {
        return studentRepository.findAllCompletedCourses1(id);
    }
 
    @Override
//    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.name")
    public List<Course> getCoursesBySemester(Integer id, Integer sem) {
        return studentRepository.findAllCoursesBySemester(id, sem);
    }
 
    @Override
//    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.name")
    public Double calculateCGPA(Integer id) {
        return studentRepository.calculateCGPA(id);
    }
 
    @Override
//    @PreAuthorize("hasRole('ADMIN') or #id.toString() == authentication.name")
    public Course getParticularCourse(Integer id, Long courseId) {
        return studentRepository.findCourseForStudent(id, courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found for this student"));
    }
}
 
