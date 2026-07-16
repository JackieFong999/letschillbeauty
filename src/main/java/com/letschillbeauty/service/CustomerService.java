package com.letschillbeauty.service;

import com.letschillbeauty.dto.PagedResponse;
import com.letschillbeauty.dto.UserDto;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.enums.AccountStatus;
import com.letschillbeauty.enums.Role;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.mapper.UserMapper;
import com.letschillbeauty.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public CustomerService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public PagedResponse<UserDto> getCustomers(int page, int size, String accountStatus) {
        Page<User> userPage;
        if (accountStatus != null && !accountStatus.isEmpty()) {
            userPage = userRepository.findByRoleAndStatus(
                    Role.CUSTOMER,
                    AccountStatus.valueOf(accountStatus.toUpperCase()),
                    PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "firstName")));
        } else {
            userPage = userRepository.findByRole(Role.CUSTOMER,
                    PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "firstName")));
        }

        List<UserDto> content = userPage.getContent().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());

        return new PagedResponse<>(content, userPage.getNumber(), userPage.getSize(),
                userPage.getTotalElements(), userPage.getTotalPages(), userPage.isLast());
    }

    @Transactional
    public UserDto approveCustomer(Long customerId) {
        User user = userRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", customerId));
        user.setStatus(AccountStatus.APPROVED);
        user = userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Transactional
    public UserDto rejectCustomer(Long customerId) {
        User user = userRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", customerId));
        user.setStatus(AccountStatus.REJECTED);
        user = userRepository.save(user);
        return userMapper.toDto(user);
    }

    public List<UserDto> getPendingCustomers() {
        return userRepository.findByRoleAndStatus(Role.CUSTOMER, AccountStatus.PENDING).stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }
}
