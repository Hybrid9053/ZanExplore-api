package tz.ac.zanexplore.wt.zanexplore_api.controller;

import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ReviewResponseDto>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ReviewResponseDto> create(@Valid @RequestBody ReviewCreateDto dto) {
        ReviewResponseDto saved = service.create(dto);
        return ResponseEntity.created(URI.create("/api/reviews/" + saved.reviewId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> update(@PathVariable Integer id, @Valid @RequestBody ReviewUpdateDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
