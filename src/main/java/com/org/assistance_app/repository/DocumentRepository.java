package com.org.assistance_app.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.org.assistance_app.entity.Department;
import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.DocumentStatus;


public interface DocumentRepository extends JpaRepository<DocumentData, Long> {

	@Modifying
	@Transactional
	@Query("""
			    UPDATE DocumentData d
			    SET d.status = :newStatus
			    WHERE d.id = :id
			      AND d.status = "PROCESSING"

			""")
	long updateStatusById( @Param("id") Long id,
			@Param("newStatus") DocumentStatus newStatus);

	List<DocumentData> findByStatusAndAndDepartmentIn(DocumentStatus status, Set<Department> departments);


}