package com.Transpo.transpo.dto;

import java.util.List;

public class BusRatingAggregateResponse {
    private Long busId;
    private double average;
    private int count;
    private List<BusRatingDTO> ratings;

    public BusRatingAggregateResponse() {
    }

    public BusRatingAggregateResponse(Long busId, double average, int count, List<BusRatingDTO> ratings) {
        this.busId = busId;
        this.average = average;
        this.count = count;
        this.ratings = ratings;
    }

    public Long getBusId() {
        return busId;
    }

    public void setBusId(Long busId) {
        this.busId = busId;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<BusRatingDTO> getRatings() {
        return ratings;
    }

    public void setRatings(List<BusRatingDTO> ratings) {
        this.ratings = ratings;
    }
}
