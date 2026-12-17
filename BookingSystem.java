import java.io.FileWriter;
import java.io.IOException;

class BookingSystem {

    private Seat[][] seats;

    public BookingSystem(int rows, int cols) {

        seats = new Seat[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i < rows / 2)
                    seats[i][j] = new SleeperSeat(i, j);
                else
                    seats[i][j] = new ACSeat(i, j);
            }
        }
    }

    public Seat getSeat(int r, int c) {
        return seats[r][c];
    }

    public Ticket bookSeat(Seat seat, Journey journey, String classType)
            throws Exception {

        if (seat.isBooked()) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

        seat.book();

        int fare = FareCalculator.getFare(
                journey.getSource(),
                journey.getDestination(),
                classType
        );

        Ticket ticket = new Ticket(journey, seat, fare);

        FileWriter fw = new FileWriter("ticket_" + System.currentTimeMillis() + ".txt");
        fw.write(ticket.generateTicket());
        fw.close();

        return ticket;
    }
}