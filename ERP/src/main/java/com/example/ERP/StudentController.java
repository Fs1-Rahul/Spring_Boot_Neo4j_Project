package com.example.ERP;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
 

@RestController
@RequestMapping("/api/students")
public class StudentController {
 
    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;
 
    // View all enrolled courses
    @GetMapping("/{id}/courses/enrolled")
    public ResponseEntity<List<Course>> getEnrolledCourses() {
        return ResponseEntity.ok(courseRepository.findAll());
    }
 
    // View all completed courses
    @GetMapping("/{id}/courses/completed")
    public ResponseEntity<List<Course>> getCompletedCourses() {
    	ResponseEntity<List<Course>> t= ResponseEntity.ok(studentRepository.findAllCourses());
    	return t;
    }
 
    // View a specific course (enrolled or completed)
    @GetMapping("/{id}/courses/{courseId}")
    public ResponseEntity<Course> getParticularCourse(@PathVariable Integer id, @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.getParticularCourse(id, courseId));
    }
 
    // View courses by semester
    @GetMapping("/{id}/semester/{sem}")
    public ResponseEntity<List<Course>> getCoursesBySemester(@PathVariable Integer id, @PathVariable Integer sem) {
        return ResponseEntity.ok(studentService.getCoursesBySemester(id, sem));
    }
 
    // Get calculated CGPA
    @GetMapping("/{id}/cgpa")
    public ResponseEntity<Double> getCGPA(@PathVariable Integer id) {
        return ResponseEntity.ok(studentService.calculateCGPA(id));
    }
 
    // Standard CRUD: Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Integer id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }
}
 
