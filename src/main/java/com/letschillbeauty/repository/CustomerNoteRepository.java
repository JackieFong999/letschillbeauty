package com.letschillbeauty.repository;

import com.letschillbeauty.entity.CustomerNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerNoteRepository extends JpaRepository<CustomerNote, Long> {

    List<CustomerNote> findByCustomerIdOrderByCreatedDateDesc(Long customerId);

    List<CustomerNote> findByStaffIdOrderByCreatedDateDesc(Long staffId);
}
