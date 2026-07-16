package tz.ac.zanexplore.wt.zanexplore_api.service;

import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.PaymentUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.Payment;
import tz.ac.zanexplore.wt.zanexplore_api.exception.PaymentNotFoundException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<PaymentResponseDto> findAll() {
        return repository.findAll().stream().map(PaymentResponseDto::from).toList();
    }

    @Transactional(readOnly = true)
    public PaymentResponseDto findById(Integer id) {
        Payment p = repository.findById(id).orElseThrow(() -> new PaymentNotFoundException(id));
        return PaymentResponseDto.from(p);
    }

    public PaymentResponseDto create(PaymentCreateDto dto) {
        Payment p = new Payment();
        p.setBookingId(dto.bookingId());
        p.setAmount(dto.amount());
        return PaymentResponseDto.from(repository.save(p));
    }

    public PaymentResponseDto update(Integer id, PaymentUpdateDto dto) {
        Payment p = repository.findById(id).orElseThrow(() -> new PaymentNotFoundException(id));
        p.setBookingId(dto.bookingId());
        p.setAmount(dto.amount());
        return PaymentResponseDto.from(p);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new PaymentNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
