package cinema;

public class Seat {
    private String seatNumber;
    private boolean booked;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public String getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booked; }
    public void book() { this.booked = true; }

    @Override
    public String toString() {
        return seatNumber + (booked ? " (Booked)" : " (Available)");
    }
}
