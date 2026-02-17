package com.Transpo.transpo.controller;

import com.Transpo.transpo.dto.BusRatingAggregateResponse;
import com.Transpo.transpo.model.BusRating;
import com.Transpo.transpo.service.RatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PostMapping
    public ResponseEntity<?> submit(@RequestBody Map<String, Object> payload, Principal principal) {
        Object scheduleIdObj = payload.get("scheduleId");
        Object ratingObj = payload.get("rating");
        String comment = (String) payload.getOrDefault("comment", null);

        if (scheduleIdObj == null || ratingObj == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "scheduleId and rating are required"));
        }

        Long scheduleId = Long.valueOf(String.valueOf(scheduleIdObj));
        int rating = Integer.parseInt(String.valueOf(ratingObj));

        try {
            BusRating saved = ratingService.submitRating(scheduleId, rating, comment, principal);
            return ResponseEntity.ok(Map.of(
                    "message", "Rating submitted",
                    "busId", saved.getBus() != null ? saved.getBus().getId() : null,
                    "scheduleId", saved.getSchedule() != null ? saved.getSchedule().getId() : null,
                    "rating", saved.getRating()));
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @GetMapping("/bus/{busId}")
    public ResponseEntity<BusRatingAggregateResponse> list(@PathVariable Long busId) {
        return ResponseEntity.ok(ratingService.getRatingsForBus(busId));
    }
}
