package Enums;

public enum ReservationPolicy {
    FREE_CANCELLATION("Free cancellation"),
    NO_PREPAYMENT("No prepayment"),
        BOOK_WITHOUT_CREDIT_CARD("Book without credit card");

    private final String label;
    ReservationPolicy(String label) {
        this.label = label; }
    public String getLabel() {
        return label; }
}
