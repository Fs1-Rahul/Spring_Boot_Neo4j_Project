package com.example.ERP;


import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
 

@Repository
public interface CourseRepository extends Neo4jRepository<Course, Integer> {

	
}
 