package com.deloitte.issue.repositroy;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.entity.Priority;
import com.deloitte.issue.entity.Status;
import com.deloitte.issue.entity.Type;

/**
 * Repository for Issue entity operations.
 */
public interface IssueRepository extends JpaRepository<Issue, Integer>{
	public List<Issue> findByAssigneeID(int id);
	
	public List<Issue> findByProjectId(int id);
	
	public List<Issue> findByPriority(Priority priority);
	
	public List<Issue> findByType(Type type);
	
	public List<Issue> findByStatus(Status status);
	
	public List<Issue> findByCreatedBy(int createdBy);
	
	@Query("SELECT i FROM Issue i WHERE "
		     + "i.tags LIKE %:keyword% "
		     + "OR i.description LIKE %:keyword% "
		     + "OR i.summary LIKE %:keyword%")
	public List<Issue> findByTagsDescriptionSummary(@Param("keyword") String keyword);
}
