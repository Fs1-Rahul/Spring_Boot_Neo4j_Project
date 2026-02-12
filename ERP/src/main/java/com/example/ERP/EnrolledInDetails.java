package com.example.ERP;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;
 

@RelationshipProperties
public class EnrolledInDetails {
 
	@RelationshipId
	private Long id;
    private Integer semester;
 
    private String enrollmentDate;
    private String status; // e.g., "Active", "Dropped"
 
    @TargetNode
    private Course course;

    public EnrolledInDetails() {}
 
    
    public Integer getSemester() {
		return semester;
	}

    
	public long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public void setSemester(Integer semester) {
		this.semester = semester;
	}


	public String getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(String enrollmentDate) { this.enrollmentDate = enrollmentDate; }
 
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
 
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
 
