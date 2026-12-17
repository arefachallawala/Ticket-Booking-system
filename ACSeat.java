class ACSeat extends Seat {

    public ACSeat(int row, int col) {
        super(row, col);
    }

    public double calculateFare(double distance) {
        return distance * 2.0 ; // AC extra charge
    }
}