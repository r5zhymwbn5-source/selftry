package com.clawedpen.service.impl;

import com.clawedpen.dto.BookingDto;
import com.clawedpen.entity.Booking;
import com.clawedpen.mapper.BookingMapper;
import com.clawedpen.service.BookingService;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 预约业务实现类
 */
@Service
public class BookingServiceImpl implements BookingService {

    private final BookingMapper bookingMapper;

    public BookingServiceImpl(BookingMapper bookingMapper) {
        this.bookingMapper = bookingMapper;
    }

    @Override
    public List<BookingDto> findAll() {
        return bookingMapper.findAll();
    }

    @Override
    public List<BookingDto> findByUserId(Integer userId) {
        return bookingMapper.findByUserId(userId);
    }

    @Override
    public Booking findById(Integer id) {
        return bookingMapper.findById(id);
    }

    @Override
    public int add(Booking booking) {
        // 检查时间冲突
        int conflict = bookingMapper.checkConflict(booking.getRoomId(),
                booking.getStartTime(), booking.getEndTime());
        if (conflict > 0) {
            return -1; // 时间段冲突
        }
        booking.setStatus(1); // 默认待审核状态
        return bookingMapper.insert(booking);
    }

    @Override
    public int approve(Integer id, Integer status, String adminComment) {
        return bookingMapper.updateStatus(id, status, adminComment);
    }

    @Override
    public int cancel(Integer id) {
        return bookingMapper.cancelById(id);
    }

    @Override
    public long countToday() {
        return bookingMapper.countToday();
    }

    @Override
    public long countPending() {
        return bookingMapper.countPending();
    }

    @Override
    public long countApproved() {
        return bookingMapper.countApproved();
    }
}