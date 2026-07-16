package tz.ac.zanexplore.wt.zanexplore_api.service;

import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ReviewUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.Review;
import tz.ac.zanexplore.wt.zanexplore_api.exception.ReviewNotFoundException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ReviewResponseDto> findAll() {
        return repository.findAll().stream()
                .map(ReviewResponseDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReviewResponseDto findById(Integer id) {
        Review r = repository.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException(id));
        return ReviewResponseDto.from(r);
    }

    public ReviewResponseDto create(ReviewCreateDto dto) {
        Review r = new Review();
        r.setServiceId(dto.serviceId());
        r.setRating(dto.rating());
        r.setComment(dto.comment());
        return ReviewResponseDto.from(repository.save(r));
    }

    public ReviewResponseDto update(Integer id, ReviewUpdateDto dto) {
        Review r = repository.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException(id));
        r.setServiceId(dto.serviceId());
        r.setRating(dto.rating());
        r.setComment(dto.comment());
        return ReviewResponseDto.from(r);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new ReviewNotFoundException(id);
        }
        repository.deleteById(id);
    }
}