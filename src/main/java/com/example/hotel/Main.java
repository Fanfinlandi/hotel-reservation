package com.example.hotel;

import com.example.hotel.application.service.ReservationService;
import com.example.hotel.domain.model.Reservation;
import com.example.hotel.inmemory.InMemoryReservationRepository;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var repository = new InMemoryReservationRepository();
        var service = new ReservationService(repository);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Dodaj rezerwację");
            System.out.println("2. Pokaż wszystkie rezerwacje");
            System.out.println("3. Wyjdź");
            System.out.print("Wybierz opcję: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Podaj ID rezerwacji: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Podaj datę startu (YYYY-MM-DD): ");
                    String start = scanner.nextLine();
                    System.out.print("Podaj datę końca (YYYY-MM-DD): ");
                    String end = scanner.nextLine();

                    Reservation reservation = new Reservation(
                            id, null, null,
                            LocalDate.parse(start),
                            LocalDate.parse(end)
                    );
                    service.create(reservation);
                    System.out.println("Dodano rezerwację ID: " + id);
                    break;
                case 2:
                    service.getAll().forEach(r ->
                            System.out.println("ID: " + r.getId() + " od " + r.getStartDate() + " do " + r.getEndDate())
                    );
                    break;
                case 3:
                    System.out.println("Koniec programu.");
                    return;
                default:
                    System.out.println("Niepoprawna opcja!");
            }
        }
    }
}
