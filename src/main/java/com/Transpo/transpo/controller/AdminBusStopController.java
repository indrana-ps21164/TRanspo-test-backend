package com.Transpo.transpo.controller;

import com.Transpo.transpo.dto.BusStopDTO;
import com.Transpo.transpo.service.BusStopService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminBusStopController {

    private final BusStopService busStopService;

    public AdminBusStopController(BusStopService busStopService) {
        this.busStopService = busStopService;
    }

    // List stops for a route
    @GetMapping("/routes/{routeId}/stops")
    public ResponseEntity<List<BusStopDTO>> list(@PathVariable Long routeId) {
        return ResponseEntity.ok(busStopService.listByRoute(routeId));
    }

    // Create a stop for a route
    @PostMapping("/routes/{routeId}/stops")
    public ResponseEntity<BusStopDTO> create(@PathVariable Long routeId, @RequestBody BusStopDTO dto) {
        return ResponseEntity.ok(busStopService.create(routeId, dto));
    }

    // Update a stop (including price)
    @PutMapping("/stops/{id}")
    public ResponseEntity<BusStopDTO> update(@PathVariable Long id, @RequestBody BusStopDTO dto) {
        return ResponseEntity.ok(busStopService.update(id, dto));
    }

    // Delete a stop
    @DeleteMapping("/stops/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        busStopService.delete(id);
        return ResponseEntity.ok().build();
    }
}
