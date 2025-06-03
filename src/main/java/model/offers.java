package model;

public class offers {
    private String ReservationPolicy;
    private String ReviewScore;

    public offers(String reservationPolicy, String reviewScore) {
        ReservationPolicy = reservationPolicy;
        ReviewScore = reviewScore;
    }

    public String getReservationPolicy() {
        return ReservationPolicy;
    }

    public void setReservationPolicy(String reservationPolicy) {
        ReservationPolicy = reservationPolicy;
    }

    public String getReviewScore() {
        return ReviewScore;
    }

    public void setReviewScore(String reviewScore) {
        ReviewScore = reviewScore;
    }
}
