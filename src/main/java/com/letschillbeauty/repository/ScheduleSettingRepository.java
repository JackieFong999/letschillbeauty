package com.letschillbeauty.repository;

import com.letschillbeauty.entity.ScheduleSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleSettingRepository extends JpaRepository<ScheduleSetting, Long> {

    List<ScheduleSetting> findByStaffId(Long staffId);

    List<ScheduleSetting> findByStaffIdAndIsAvailableTrue(Long staffId);

    Optional<ScheduleSetting> findByStaffIdAndDayOfWeek(Long staffId, String dayOfWeek);
}
