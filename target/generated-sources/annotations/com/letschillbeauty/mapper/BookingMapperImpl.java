package com.letschillbeauty.mapper;

import com.letschillbeauty.dto.BookingResponse;
import com.letschillbeauty.entity.Booking;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.entity.SalonService;
import com.letschillbeauty.entity.Staff;
import com.letschillbeauty.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-17T00:07:54+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class BookingMapperImpl implements BookingMapper {

    @Override
    public BookingResponse toResponse(Booking booking) {
        if ( booking == null ) {
            return null;
        }

        BookingResponse bookingResponse = new BookingResponse();

        bookingResponse.setCustomerId( bookingCustomerId( booking ) );
        bookingResponse.setStaffId( bookingStaffId( booking ) );
        bookingResponse.setStaffName( bookingStaffName( booking ) );
        bookingResponse.setServiceId( bookingSalonServiceId( booking ) );
        bookingResponse.setServiceName( bookingSalonServiceName( booking ) );
        bookingResponse.setBranchId( bookingBranchId( booking ) );
        bookingResponse.setBranchName( bookingBranchName( booking ) );
        bookingResponse.setId( booking.getId() );
        bookingResponse.setBookingDate( booking.getBookingDate() );
        bookingResponse.setStartTime( booking.getStartTime() );
        bookingResponse.setEndTime( booking.getEndTime() );
        bookingResponse.setNotes( booking.getNotes() );
        bookingResponse.setTotalPrice( booking.getTotalPrice() );
        bookingResponse.setCreatedDate( booking.getCreatedDate() );

        bookingResponse.setCustomerName( booking.getCustomer().getFirstName() + ' ' + booking.getCustomer().getLastName() );
        bookingResponse.setStatus( booking.getStatus().name() );

        return bookingResponse;
    }

    private Long bookingCustomerId(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        User customer = booking.getCustomer();
        if ( customer == null ) {
            return null;
        }
        Long id = customer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long bookingStaffId(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        Staff staff = booking.getStaff();
        if ( staff == null ) {
            return null;
        }
        Long id = staff.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String bookingStaffName(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        Staff staff = booking.getStaff();
        if ( staff == null ) {
            return null;
        }
        String name = staff.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long bookingSalonServiceId(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        SalonService salonService = booking.getSalonService();
        if ( salonService == null ) {
            return null;
        }
        Long id = salonService.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String bookingSalonServiceName(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        SalonService salonService = booking.getSalonService();
        if ( salonService == null ) {
            return null;
        }
        String name = salonService.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long bookingBranchId(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        Branch branch = booking.getBranch();
        if ( branch == null ) {
            return null;
        }
        Long id = branch.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String bookingBranchName(Booking booking) {
        if ( booking == null ) {
            return null;
        }
        Branch branch = booking.getBranch();
        if ( branch == null ) {
            return null;
        }
        String name = branch.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
