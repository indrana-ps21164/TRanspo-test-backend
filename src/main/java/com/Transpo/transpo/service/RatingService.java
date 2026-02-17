package com.Transpo.transpo.service;

import com.Transpo.transpo.dto.BusRatingAggregateResponse;
import com.Transpo.transpo.dto.BusRatingDTO;
import com.Transpo.transpo.model.BusRating;
import com.Transpo.transpo.model.Schedule;
import com.Transpo.transpo.repository.BusRatingRepository;
import com.Transpo.transpo.repository.ReservationRepository;
import com.Transpo.transpo.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RatingService {

    private final BusRatingRepository busRatingRepository;
    private final ReservationRepository reservationRepository;
    private final ScheduleRepository scheduleRepository;

    public RatingService(BusRatingRepository busRatingRepository,
            ReservationRepository reservationRepository,
            ScheduleRepository scheduleRepository) {
        this.busRatingRepository = busRatingRepository;
        this.reservationRepository = reservationRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Transactional
    public BusRating submitRating(Long scheduleId, int rating, String comment, Principal principal) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        String username = principal.getName();

        // ensure schedule exists
        Optional<Schedule> opt = scheduleRepository.findById(scheduleId);
        Schedule schedule = opt.orElseThrow(() -> new IllegalArgumentException("Schedule not found"));

        // ensure user has at least a reservation for this schedule (not necessarily
        // paid)
        boolean hasReservation = reservationRepository.existsByScheduleIdAndUsername(scheduleId, username);
        if (!hasReservation) {
            throw new IllegalStateException("You can rate only after reserving a seat for this journey");
        }

        // prevent duplicate rating per journey
        if (busRatingRepository.existsByUsernameAndScheduleId(username, scheduleId)) {
            throw new IllegalStateException("You already rated this journey");
        }

        BusRating br = new BusRating(schedule.getBus(), schedule, username, rating, comment);
        return busRatingRepository.save(br);
    }

    @Transactional(readOnly = true)
    public BusRatingAggregateResponse getRatingsForBus(Long busId) {
        List<BusRatingDTO> list = busRatingRepository.findByBusIdOrderByCreatedAtDesc(busId)
                .stream()
                .map(br -> new BusRatingDTO(
                        br.getBus() != null ? br.getBus().getId() : null,
                        br.getSchedule() != null ? br.getSchedule().getId() : null,
                        br.getUsername(),
                        br.getRating(),
                        br.getComment(),
                        br.getCreatedAt()))
                .collect(Collectors.toList());
        Double avg = busRatingRepository.averageForBus(busId);
        return new BusRatingAggregateResponse(busId, avg == null ? 0.0 : avg, list.size(), list);
    }
}
