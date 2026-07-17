package com.letschillbeauty.repository;

import com.letschillbeauty.entity.ScheduleSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleSettingRepository extends JpaRepository<ScheduleSetting, Long> {

    List<ScheduleSetting> findByBranchId(Long branchId);

    Optional<ScheduleSetting> findByBranchIdAndDayOfWeek(Long branchId, Integer dayOfWeek);
}
