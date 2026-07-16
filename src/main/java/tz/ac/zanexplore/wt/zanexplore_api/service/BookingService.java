package tz.ac.zanexplore.wt.zanexplore_api.service;

import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.Booking;
import tz.ac.zanexplore.wt.zanexplore_api.exception.BookingNotFoundException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<BookingResponseDto> findAll() {
        return repository.findAll().stream().map(BookingResponseDto::from).toList();
    }

    @Transactional(readOnly = true)
    public BookingResponseDto findById(Integer id) {
        Booking b = repository.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
        return BookingResponseDto.from(b);
    }

    public BookingResponseDto create(BookingCreateDto dto) {
        Booking b = new Booking();
        b.setTouristId(dto.touristId());
        b.setServiceId(dto.serviceId());
        b.setBookingDate(dto.bookingDate());
        return BookingResponseDto.from(repository.save(b));
    }

    public BookingResponseDto update(Integer id, BookingUpdateDto dto) {
        Booking b = repository.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
        b.setTouristId(dto.touristId());
        b.setServiceId(dto.serviceId());
        b.setBookingDate(dto.bookingDate());
        return BookingResponseDto.from(b);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new BookingNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
