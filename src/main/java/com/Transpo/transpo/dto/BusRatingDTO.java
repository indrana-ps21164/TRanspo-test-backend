package com.Transpo.transpo.dto;

import java.time.LocalDateTime;

public class BusRatingDTO {
    private Long busId;
    private Long scheduleId;
    private String username;
    private int rating;
    private String comment;
    private LocalDateTime createdAt;

    public BusRatingDTO() {
    }

    public BusRatingDTO(Long busId, Long scheduleId, String username, int rating, String comment,
            LocalDateTime createdAt) {
        this.busId = busId;
        this.scheduleId = scheduleId;
        this.username = username;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public Long getBusId() {
        return busId;
    }

    public void setBusId(Long busId) {
        this.busId = busId;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
