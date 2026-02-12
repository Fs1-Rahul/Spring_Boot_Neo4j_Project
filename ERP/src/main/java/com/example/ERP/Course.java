package com.example.ERP;
 
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
 
@Node("Course")
public class Course {
 
    @Id
    private Integer courseId;
    private String courseName;
    private Integer credits;
    private String department;
    private Integer semesterOfferedIn;
 
    // Default constructor required by Spring Data
    public Course() {}
 
    // Parameterized constructor for easy object creation
    public Course(Integer courseId, String courseName, Integer credits, String department, Integer semesterOfferedIn) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.semesterOfferedIn = semesterOfferedIn;
    }
 
    // Getters and Setters
    public Integer getCourseId() {
        return courseId;
    }
 
    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }
 
    public String getCourseName() {
        return courseName;
    }
 
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
 
    public Integer getCredits() {
        return credits;
    }
 
    public void setCredits(Integer credits) {
        this.credits = credits;
    }
 
    public String getDepartment() {
        return department;
    }
 
    public void setDepartment(String department) {
        this.department = department;
    }
 
    public Integer getSemesterOfferedIn() {
        return semesterOfferedIn;
    }
 
    public void setSemesterOfferedIn(Integer semesterOfferedIn) {
        this.semesterOfferedIn = semesterOfferedIn;
    }
}