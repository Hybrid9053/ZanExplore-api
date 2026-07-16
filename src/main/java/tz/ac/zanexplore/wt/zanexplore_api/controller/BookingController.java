package tz.ac.zanexplore.wt.zanexplore_api.controller;

import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.BookingUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<BookingResponseDto>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDto> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<BookingResponseDto> create(@Valid @RequestBody BookingCreateDto dto) {
        BookingResponseDto saved = service.create(dto);
        return ResponseEntity.created(URI.create("/api/bookings/" + saved.bookingId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponseDto> update(@PathVariable Integer id, @Valid @RequestBody BookingUpdateDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
