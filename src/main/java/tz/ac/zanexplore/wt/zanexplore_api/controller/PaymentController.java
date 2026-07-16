package tz.ac.zanexplore.wt.zanexplore_api.controller;

import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponseDto>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<PaymentResponseDto> create(@Valid @RequestBody PaymentCreateDto dto) {
        PaymentResponseDto saved = service.create(dto);
        return ResponseEntity.created(URI.create("/api/payments/" + saved.paymentId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> update(@PathVariable Integer id, @Valid @RequestBody PaymentUpdateDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
