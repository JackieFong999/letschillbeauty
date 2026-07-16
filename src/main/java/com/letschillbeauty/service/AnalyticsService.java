package com.letschillbeauty.service;

import com.letschillbeauty.entity.Booking;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.enums.BookingStatus;
import com.letschillbeauty.enums.Role;
import com.letschillbeauty.repository.BookingRepository;
import com.letschillbeauty.repository.ReviewRepository;
import com.letschillbeauty.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;

    public AnalyticsService(BookingRepository bookingRepository, UserRepository userRepository,
                            ReviewRepository reviewRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.reviewRepository = reviewRepository;
    }

    public static class DashboardStats {
        private long totalBookings;
        private long totalCustomers;
        private long totalConfirmedBookings;
        private long totalCompletedBookings;
        private long todayBookings;
        private double revenueToday;

        public DashboardStats() {}

        public DashboardStats(long totalBookings, long totalCustomers, long totalConfirmedBookings,
                              long totalCompletedBookings, long todayBookings, double revenueToday) {
            this.totalBookings = totalBookings;
            this.totalCustomers = totalCustomers;
            this.totalConfirmedBookings = totalConfirmedBookings;
            this.totalCompletedBookings = totalCompletedBookings;
            this.todayBookings = todayBookings;
            this.revenueToday = revenueToday;
        }

        public long getTotalBookings() { return totalBookings; }
        public void setTotalBookings(long totalBookings) { this.totalBookings = totalBookings; }
        public long getTotalCustomers() { return totalCustomers; }
        public void setTotalCustomers(long totalCustomers) { this.totalCustomers = totalCustomers; }
        public long getTotalConfirmedBookings() { return totalConfirmedBookings; }
        public void setTotalConfirmedBookings(long totalConfirmedBookings) { this.totalConfirmedBookings = totalConfirmedBookings; }
        public long getTotalCompletedBookings() { return totalCompletedBookings; }
        public void setTotalCompletedBookings(long totalCompletedBookings) { this.totalCompletedBookings = totalCompletedBookings; }
        public long getTodayBookings() { return todayBookings; }
        public void setTodayBookings(long todayBookings) { this.todayBookings = todayBookings; }
        public double getRevenueToday() { return revenueToday; }
        public void setRevenueToday(double revenueToday) { this.revenueToday = revenueToday; }
    }

    public static class RevenueData {
        private String month;
        private double amount;

        public RevenueData() {}

        public RevenueData(String month, double amount) {
            this.month = month;
            this.amount = amount;
        }

        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }
        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }
    }

    public DashboardStats getDashboardStats() {
        List<Booking> allBookings = bookingRepository.findAll();
        long totalCustomers = userRepository.countByRole(Role.CUSTOMER);

        long confirmed = allBookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.CONFIRMED).count();
        long completed = allBookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.COMPLETED).count();

        LocalDate today = LocalDate.now();
        List<Booking> todayBookingsList = allBookings.stream()
                .filter(b -> b.getBookingDate() != null && b.getBookingDate().equals(today))
                .toList();

        double revenueToday = todayBookingsList.stream()
                .filter(b -> b.getStatus() == BookingStatus.COMPLETED || b.getStatus() == BookingStatus.CONFIRMED)
                .mapToDouble(b -> b.getTotalPrice() != null ? b.getTotalPrice().doubleValue() : 0.0)
                .sum();

        return new DashboardStats(
                allBookings.size(),
                totalCustomers,
                confirmed,
                completed,
                todayBookingsList.size(),
                revenueToday
        );
    }

    public List<RevenueData> getMonthlyRevenue(int year) {
        List<Booking> completedBookings = bookingRepository.findAll().stream()
                .filter(b -> b.getStatus() == BookingStatus.COMPLETED && b.getCreatedDate() != null
                        && b.getCreatedDate().getYear() == year)
                .toList();

        Map<String, Double> revenueByMonth = new LinkedHashMap<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                           "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        for (String month : months) {
            revenueByMonth.put(month, 0.0);
        }

        for (Booking booking : completedBookings) {
            String month = months[booking.getCreatedDate().getMonthValue() - 1];
            double amount = booking.getTotalPrice() != null ? booking.getTotalPrice().doubleValue() : 0.0;
            revenueByMonth.merge(month, amount, Double::sum);
        }

        return revenueByMonth.entrySet().stream()
                .map(e -> new RevenueData(e.getKey(), e.getValue()))
                .toList();
    }
}
