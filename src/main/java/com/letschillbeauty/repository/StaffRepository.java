package com.letschillbeauty.repository;

import com.letschillbeauty.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    List<Staff> findByBranchId(Long branchId);

    List<Staff> findByBranchIdAndIsActiveTrue(Long branchId);

    List<Staff> findByUserId(Long userId);
}
