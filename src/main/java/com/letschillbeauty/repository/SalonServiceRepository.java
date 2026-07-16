package com.letschillbeauty.repository;

import com.letschillbeauty.entity.SalonService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalonServiceRepository extends JpaRepository<SalonService, Long> {

    List<SalonService> findByBranchId(Long branchId);

    List<SalonService> findByBranchIdAndIsActiveTrue(Long branchId);

    List<SalonService> findByBranchIdAndCategory(Long branchId, String category);

    List<SalonService> findByBranchIdAndIsActiveTrueAndCategory(Long branchId, String category);
}
