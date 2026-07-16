package com.letschillbeauty.mapper;

import com.letschillbeauty.dto.BookingResponse;
import com.letschillbeauty.entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(target = "customerId", source = "booking.customer.id")
    @Mapping(target = "customerName", expression = "java(booking.getCustomer().getFirstName() + ' ' + booking.getCustomer().getLastName())")
    @Mapping(target = "staffId", source = "booking.staff.id")
    @Mapping(target = "staffName", source = "booking.staff.name")
    @Mapping(target = "serviceId", source = "booking.salonService.id")
    @Mapping(target = "serviceName", source = "booking.salonService.name")
    @Mapping(target = "branchId", source = "booking.branch.id")
    @Mapping(target = "branchName", source = "booking.branch.name")
    @Mapping(target = "status", expression = "java(booking.getStatus().name())")
    BookingResponse toResponse(Booking booking);
}
