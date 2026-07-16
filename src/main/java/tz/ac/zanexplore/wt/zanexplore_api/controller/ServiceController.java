package tz.ac.zanexplore.wt.zanexplore_api.controller;

import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.service.ServiceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceService service;

    public ServiceController(ServiceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ServiceResponseDto>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponseDto> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ServiceResponseDto> create(@Valid @RequestBody ServiceCreateDto dto) {
        ServiceResponseDto saved = service.create(dto);
        return ResponseEntity.created(URI.create("/api/services/" + saved.serviceId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceResponseDto> update(@PathVariable Integer id, @Valid @RequestBody ServiceUpdateDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
