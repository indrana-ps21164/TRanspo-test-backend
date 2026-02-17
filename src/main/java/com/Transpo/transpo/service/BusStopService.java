package com.Transpo.transpo.service;

import com.Transpo.transpo.dto.BusStopDTO;
import com.Transpo.transpo.mapper.BusStopMapper;
import com.Transpo.transpo.model.BusStop;
import com.Transpo.transpo.model.Route;
import com.Transpo.transpo.repository.BusStopRepository;
import com.Transpo.transpo.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BusStopService {

    private final BusStopRepository busStopRepository;
    private final RouteRepository routeRepository;

    public BusStopService(BusStopRepository busStopRepository, RouteRepository routeRepository) {
        this.busStopRepository = busStopRepository;
        this.routeRepository = routeRepository;
    }

    public List<BusStopDTO> listByRoute(Long routeId) {
        return busStopRepository.findByRouteIdOrderBySequenceAsc(routeId)
                .stream().map(BusStopMapper::toDto).collect(Collectors.toList());
    }

    public Optional<BusStopDTO> findById(Long id) {
        return busStopRepository.findById(id).map(BusStopMapper::toDto);
    }

    public BusStopDTO create(Long routeId, BusStopDTO dto) {
        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found"));
        BusStop entity = BusStopMapper.toEntity(dto);
        entity.setRoute(route);
        // Latitude/Longitude optional: default to 0.0 if not supplied
        if (entity.getLatitude() == null)
            entity.setLatitude(0.0);
        if (entity.getLongitude() == null)
            entity.setLongitude(0.0);
        if (entity.getSequence() == null) {
            // default sequence to end
            int nextSeq = busStopRepository.findByRouteIdOrderBySequenceAsc(routeId).size() + 1;
            entity.setSequence(nextSeq);
        }
        BusStop saved = busStopRepository.save(entity);
        return BusStopMapper.toDto(saved);
    }

    public BusStopDTO update(Long id, BusStopDTO dto) {
        BusStop updated = busStopRepository.findById(id).map(existing -> {
            if (dto.getName() != null)
                existing.setName(dto.getName());
            if (dto.getLatitude() != null)
                existing.setLatitude(dto.getLatitude());
            if (dto.getLongitude() != null)
                existing.setLongitude(dto.getLongitude());
            if (dto.getSequence() != null)
                existing.setSequence(dto.getSequence());
            if (dto.getPrice() != null)
                existing.setPrice(dto.getPrice());
            return busStopRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Bus stop not found"));
        return BusStopMapper.toDto(updated);
    }

    public void delete(Long id) {
        busStopRepository.deleteById(id);
    }
}
