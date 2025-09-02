package com.project.hotelmanagementadmin;

public class ReviewModel {
    private String bookingId;
    private float rating;
    private String reviewText;

    public ReviewModel(String bookingId, float rating, String reviewText) {
        this.bookingId = bookingId;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    public String getBookingId() {
        return bookingId;
    }

    public float getRating() {
        return rating;
    }

    public String getReviewText() {
        return reviewText;
    }
}
