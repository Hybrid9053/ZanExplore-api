package tz.ac.zanexplore.wt.zanexplore_api.service;

import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceCreateDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceResponseDto;
import tz.ac.zanexplore.wt.zanexplore_api.dto.ServiceUpdateDto;
import tz.ac.zanexplore.wt.zanexplore_api.entity.Service;
import tz.ac.zanexplore.wt.zanexplore_api.exception.ServiceNotFoundException;
import tz.ac.zanexplore.wt.zanexplore_api.repository.ServiceRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
@Transactional
public class ServiceService {

    private final ServiceRepository repository;

    public ServiceService(ServiceRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ServiceResponseDto> findAll() {
        return repository.findAll().stream().map(ServiceResponseDto::from).toList();
    }

    @Transactional(readOnly = true)
    public ServiceResponseDto findById(Integer id) {
        Service s = repository.findById(id).orElseThrow(() -> new ServiceNotFoundException(id));
        return ServiceResponseDto.from(s);
    }

    public ServiceResponseDto create(ServiceCreateDto dto) {
        Service s = new Service();
        s.setProviderId(dto.providerId());
        s.setCategory(dto.category());
        s.setPrice(dto.price());
        return ServiceResponseDto.from(repository.save(s));
    }

    public ServiceResponseDto update(Integer id, ServiceUpdateDto dto) {
        Service s = repository.findById(id).orElseThrow(() -> new ServiceNotFoundException(id));
        s.setProviderId(dto.providerId());
        s.setCategory(dto.category());
        s.setPrice(dto.price());
        return ServiceResponseDto.from(s);
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new ServiceNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
