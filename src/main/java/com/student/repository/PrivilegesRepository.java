package com.student.repository;

import com.student.model.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PrivilegesRepository extends JpaRepository<Privilege, UUID> {
}
