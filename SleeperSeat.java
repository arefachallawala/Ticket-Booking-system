class SleeperSeat extends Seat {

    public SleeperSeat(int row, int col) {
        super(row, col);
    }

    public double calculateFare(double distance) {
        return distance * 1.0;
    }
}