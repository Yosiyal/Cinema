package cinema;

public class Ticket {
    private User user;
    private Schedule schedule;
    private Seat seat;
    private Payment payment;

    public Ticket(User user, Schedule schedule, Seat seat, Payment payment) {
        this.user = user;
        this.schedule = schedule;
        this.seat = seat;
        this.payment = payment;
    }

    @Override
    public String toString() {
        return "=== TICKET ===\n" +
               "Name: " + user.getName() + "\n" +
               "Movie: " + schedule.getMovie().getTitle() + "\n" +
               "Date/Time: " + schedule.getDate() + " " + schedule.getTime() + "\n" +
               "Seat: " + seat.getSeatNumber() + "\n" +
               payment.toString() + "\n";
    }
}
