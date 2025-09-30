package cinema;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Schedule> schedules = new ArrayList<>();

        // === Hardcoded daftar film & jadwal ===
        Movie m1 = new Movie("Avengers: Endgame", "Action", 180);
        Movie m2 = new Movie("Inside Out 2", "Animation", 100);
        Movie m3 = new Movie("The Batman", "Action/Thriller", 175);

        schedules.add(new Schedule(m1, "01/10/2025", "19:00", 50000, 5));
        schedules.add(new Schedule(m1, "02/10/2025", "21:00", 55000, 5));
        schedules.add(new Schedule(m2, "01/10/2025", "17:00", 40000, 4));
        schedules.add(new Schedule(m3, "03/10/2025", "20:00", 60000, 6));

        // === User login ===
        System.out.println("=== PEMESANAN TIKET BIOSKOP ===");
        System.out.print("Masukkan nama Anda: ");
        String name = sc.nextLine();
        System.out.print("Masukkan email Anda: ");
        String email = sc.nextLine();
        User user = new User(name, email);

        // === Daftar jadwal film tersedia ===
        System.out.println("\nDaftar Jadwal Film Tersedia:");
        for (Schedule s : schedules) {
            System.out.println(s);
        }

        // === User pilih jadwal ===
        System.out.print("\nPilih ID jadwal: ");
        int pilihJadwal = Integer.parseInt(sc.nextLine().trim());
        Schedule selectedSchedule = null;
        for (Schedule s : schedules) {
            if (s.getId() == pilihJadwal) {
                selectedSchedule = s;
                break;
            }
        }

        if (selectedSchedule == null) {
            System.out.println("Jadwal tidak ditemukan!");
            sc.close();
            return;
        }

        // === Pilih metode pembayaran ===
        System.out.println("\nPilih metode pembayaran:");
        System.out.println("1. Cash");
        System.out.println("2. E-Wallet");
        System.out.print("Pilihan: ");
        int pilihPayment = Integer.parseInt(sc.nextLine().trim());

        String paymentMethod = "Cash";
        if (pilihPayment == 2) {
            paymentMethod = "E-Wallet";
        }

        // === User pesan tiket (bisa lebih dari 1) ===
        System.out.print("\nBerapa tiket yang ingin dipesan? ");
        int jumlahTiket = Integer.parseInt(sc.nextLine().trim());
        List<Ticket> tickets = new ArrayList<>();

        for (int t = 0; t < jumlahTiket; t++) {
            System.out.println("\nDaftar Kursi:");
            for (Seat seat : selectedSchedule.getSeats()) {
                System.out.println(seat);
            }
            System.out.print("Pilih nomor kursi (misal S1): ");
            String pilihSeat = sc.nextLine();
            Seat chosenSeat = null;
            for (Seat seat : selectedSchedule.getSeats()) {
                if (seat.getSeatNumber().equalsIgnoreCase(pilihSeat) && !seat.isBooked()) {
                    chosenSeat = seat;
                    seat.book();
                    break;
                }
            }
            if (chosenSeat == null) {
                System.out.println("Kursi tidak tersedia!");
                t--; // ulangi input kursi
                continue;
            }
            Payment payment = new Payment(selectedSchedule.getPrice(), paymentMethod);
            tickets.add(new Ticket(user, selectedSchedule, chosenSeat, payment));
        }

        // === Cetak tiket ===
        System.out.println("\n=== CETAK TIKET ===");
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }

        sc.close();
    }
}
