package com.example.ERP;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
 

@Repository
public interface StudentRepository extends Neo4jRepository<Student, Integer> {
 
    // 1. View a particular course for a specific student
    @Query("MATCH (s:Student {studentId: $studentId})-[:ENROLLEDIN|COMPLETED]->(c:Course {courseId: $courseId}) RETURN c")
    Optional<Course> findCourseForStudent(Integer studentId, Long courseId);
 
    // 2. View all enrolled courses
    @Query("MATCH (s:Student) Return s")
    	List<Student> findAllEnrolledCourses();
    @Query("MATCH (s:Course) Return s")
	List<Course> findAllCourses();
 
    // 3. View all completed courses
    @Query("MATCH (s:Student {studentId: 2})-[:COMPLETED]->(c:Course) RETURN c")
    List<Course> findAllCompletedCourses1(Integer studentId);
 
    // 4. View all courses in a particular semester
    @Query("MATCH (s:Student {studentId: $studentId})-[:ENROLLEDIN|COMPLETED]->(c:Course) " +
           "WHERE c.semesterOfferedIn = $semester RETURN c")
    List<Course> findAllCoursesBySemester(Integer studentId, Integer semester);
 
    // 5. Calculate CGPA using weighted average: Sum(GradePoints * Credits) / Sum(Credits)
    @Query("MATCH (s:Student {studentId: $studentId})-[r:COMPLETED]->(c:Course) " +
           "RETURN  WHEN SUM(c.credits) > 0 THEN SUM(points * c.credits) / SUM(c.credits) ELSE 0.0 END")
    Double calculateCGPA(Integer studentId);
    
    Optional<Student> findById(Integer id);
}