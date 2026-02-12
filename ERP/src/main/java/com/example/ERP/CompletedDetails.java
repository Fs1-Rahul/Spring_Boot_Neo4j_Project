package com.example.ERP;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

 
@RelationshipProperties
public class CompletedDetails {
 
	@RelationshipId
	private Long id;
    private Integer creditsEarned;
 
    private String grade;
    private String completionDate;
 
    @TargetNode
    private Course course;

	
    
    public long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}

	public Integer getCreditsEarned() {
		return creditsEarned;
	}

	public void setCreditsEarned(Integer creditsEarned) {
		this.creditsEarned = creditsEarned;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}
 
    
}