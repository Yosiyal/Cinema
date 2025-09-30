package cinema;

import java.util.ArrayList;
import java.util.List;

public class Schedule {
    private static int counter = 1;
    private int id;
    private Movie movie;
    private String date;
    private String time;
    private double price;
    private List<Seat> seats = new ArrayList<>();

    public Schedule(Movie movie, String date, String time, double price, int seatCount) {
        this.id = counter++;
        this.movie = movie;
        this.date = date;
        this.time = time;
        this.price = price;
        // generate kursi
        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat("S" + i));
        }
    }

    public int getId() { return id; }
    public Movie getMovie() { return movie; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public double getPrice() { return price; }
    public List<Seat> getSeats() { return seats; }

    @Override
    public String toString() {
        return "[" + id + "] " + movie.getTitle() + " | " + date + " " + time + " | Rp" + price;
    }
}
