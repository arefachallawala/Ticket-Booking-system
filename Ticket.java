import java.util.UUID;

class Ticket {

    private String pnr;
    private Journey journey;
    private Seat seat;
    private double fare;

    public Ticket(Journey journey, Seat seat, double fare) {
        this.pnr = UUID.randomUUID().toString().substring(0, 8);
        this.journey = journey;
        this.seat = seat;
        this.fare = fare;
    }

    public String generateTicket() {

        return "PNR: " + pnr +
                "\nJourney: " + journey.getDetails() +
                "\nSeat: " + seat.getPosition() +
                "\nFare: " + fare;
    }
}