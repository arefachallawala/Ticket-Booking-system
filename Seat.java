abstract class Seat {

    protected int row;
    protected int col;
    protected boolean isBooked;

    public Seat(int row, int col) {
        this.row = row;
        this.col = col;
        this.isBooked = false;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void book() {
        isBooked = true;
    }


    public String getPosition() {
        return "[" + row + "," + col + "]";
    }
}