package com.example.ERP;

import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Relationship;
import java.util.List;


@Node("Student")
public class Student {
	@Id
	private Integer studentId;
	private String name;
	private Long mobileNumber;
	private String email;
	private String department;
	private Integer currentSemester;
	private String address;
	private Integer yearEnrolledIn;
	
	public Integer getStudentId() {
		return studentId;
	}
	
	// Relationship: Student is currently taking these courses
    @Relationship(type = "ENROLLEDIN", direction = Relationship.Direction.OUTGOING)
    private List<Course> enrolledCourses;
 
    // Relationship: Student has finished these courses
    @Relationship(type = "COMPLETED", direction = Relationship.Direction.OUTGOING)
    private List<Course> completedCourses;
 
	public Student() {
		super();
	}

	public Student(Integer studentId, String name, Long mobileNumber, String email, String department,
			Integer currentSemester, String address, Integer yearEnrolledIn) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.email = email;
		this.department = department;
		this.currentSemester = currentSemester;
		this.address = address;
		this.yearEnrolledIn = yearEnrolledIn; 
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public Integer getCurrentSemester() {
		return currentSemester;
	}
	public void setCurrentSemester(Integer currentSemester) {
		this.currentSemester = currentSemester;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Integer getYearEnrolledIn() {
		return yearEnrolledIn;
	}
	public void setYearEnrolledIn(Integer yearEnrolledIn) {
		this.yearEnrolledIn = yearEnrolledIn;
	}


	
	public boolean removeEnrolledCourses(Course o) {
		return enrolledCourses.remove(o);
	}



	public boolean containsCompletedCourses(Course o) {
		return completedCourses.contains(o);
	}


	public boolean addCompletedCourses(Course e) {
		return completedCourses.add(e);
	}


	public boolean containsEnrolledCourses(Course o) {
		return enrolledCourses.contains(o);
	}


	public boolean addEnrolledCourses(Course e) {
		return enrolledCourses.add(e);
	}


	public boolean removeCompletedCourses(Course o) {
		return completedCourses.remove(o);
	}

	public Student orElseThrow(Object object) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Course> getEnrolledCourses() {
		return enrolledCourses;
	}

	public void setEnrolledCourses(List<Course> enrolledCourses) {
		this.enrolledCourses = enrolledCourses;
	}

	public List<Course> getCompletedCourses() {
		return completedCourses;
	}

	public void setCompletedCourses(List<Course> completedCourses) {
		this.completedCourses = completedCourses;
	}
	
	
	
	
}
