package com.letschillbeauty.repository;

import com.letschillbeauty.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findByIsActiveTrue();

    List<Branch> findByNameContainingIgnoreCase(String name);
}
