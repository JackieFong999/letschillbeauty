package com.letschillbeauty.repository;

import com.letschillbeauty.entity.User;
import com.letschillbeauty.enums.AccountStatus;
import com.letschillbeauty.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRoleAndStatus(Role role, AccountStatus status);

    List<User> findByRole(Role role);

    Page<User> findByRole(Role role, Pageable pageable);

    Page<User> findByRoleAndStatus(Role role, AccountStatus status, Pageable pageable);

    long countByRole(Role role);
}
