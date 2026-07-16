package com.letschillbeauty.service;

import com.letschillbeauty.dto.CustomerNoteDto;
import com.letschillbeauty.entity.CustomerNote;
import com.letschillbeauty.entity.Staff;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.CustomerNoteRepository;
import com.letschillbeauty.repository.StaffRepository;
import com.letschillbeauty.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {

    private final CustomerNoteRepository customerNoteRepository;
    private final UserRepository userRepository;
    private final StaffRepository staffRepository;

    public NoteService(CustomerNoteRepository customerNoteRepository,
                       UserRepository userRepository, StaffRepository staffRepository) {
        this.customerNoteRepository = customerNoteRepository;
        this.userRepository = userRepository;
        this.staffRepository = staffRepository;
    }

    public List<CustomerNoteDto> getNotesForCustomer(Long customerId) {
        return customerNoteRepository.findByCustomerIdOrderByCreatedDateDesc(customerId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<CustomerNoteDto> getNotesByStaff(Long staffId) {
        return customerNoteRepository.findByStaffIdOrderByCreatedDateDesc(staffId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CustomerNoteDto createNote(Long customerId, Long staffId, String content) {
        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", customerId));

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", staffId));

        CustomerNote note = CustomerNote.builder()
                .customer(customer)
                .staff(staff)
                .content(content)
                .build();

        note = customerNoteRepository.save(note);
        return toDto(note);
    }

    @Transactional
    public void deleteNote(Long noteId) {
        customerNoteRepository.deleteById(noteId);
    }

    private CustomerNoteDto toDto(CustomerNote note) {
        CustomerNoteDto dto = new CustomerNoteDto();
        dto.setId(note.getId());
        dto.setCustomerId(note.getCustomer().getId());
        dto.setCustomerName(note.getCustomer().getFirstName() + " " + note.getCustomer().getLastName());
        dto.setStaffId(note.getStaff().getId());
        dto.setStaffName(note.getStaff().getName());
        dto.setContent(note.getContent());
        dto.setCreatedDate(note.getCreatedDate());
        return dto;
    }
}
