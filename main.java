package test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

 //Represents a person (reserver) who books reservations.
 
class Reserver {
    private String name;
    private final Map<Integer, Reservation> reservations = new HashMap<>();

    public Reserver(String name) {
        this.name = name;
    }

    // Add a reservation to this reserver
    public void addReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null.");
        }
        reservations.put(reservation.getNumber(), reservation);
    }

    // Remove a reservation by its unique number
    public void removeReservation(int reservationNumber) {
        if (reservationNumber <= 0) {
            throw new IllegalArgumentException("Reservation number must be positive.");
        }
        if (!reservations.containsKey(reservationNumber)) {
            throw new IllegalArgumentException("Reservation not found in reserver's list.");
        }
        reservations.remove(reservationNumber);
        System.out.println("Reservation " + reservationNumber + " removed from " + name + "'s list.");
    }

    public String getName() {
        return name;
    }
}

//Represent rooms in guest house
class Room {
    private final int number;
    private boolean occupied = false;

    public Room(int number) {
        this.number = number;
    }

    // Allocate the room to a reservation
    public void allocate() {
        if (occupied) {
            throw new IllegalStateException("Room " + number + " is already occupied.");
        }
        occupied = true;
    }

    // Deallocate the room after cancellation
    public void deallocate(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null for deallocation.");
        }
        if (!occupied) {
            throw new IllegalStateException("Room " + number + " is not occupied.");
        }
        occupied = false;
        System.out.println("Room " + number + " deallocated from reservation " + reservation.getNumber());
    }

    public int getNumber() {
        return number;
    }

    public boolean isOccupied() {
        return occupied;
    }
}


//Represents a reservation with unique number, room, and reserver.

class Reservation {
    private final int number;
    private final Date startDate;
    private final Date endDate;
    private final Room room;
    private final Reserver reserver;

    public Reservation(int number, Date startDate, Date endDate, Room room, Reserver reserver) {
        this.number = number;
        this.startDate = startDate;
        this.endDate = endDate;
        this.room = room;
        this.reserver = reserver;
    }

    public int getNumber() {
        return number;
    }

    public Room getRoom() {
        return room;
    }

    public Reserver getReserver() {
        return reserver;
    }
}


 //Guest house manages all reservations and rooms.

class GuestHouse {
    private final String name;
    private final Map<Integer, Reservation> reservations = new HashMap<>();

    public GuestHouse(String name) {
        this.name = name;
    }

    // Add a new reservation
    public void addReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null.");
        }
        reservations.put(reservation.getNumber(), reservation);
        reservation.getRoom().allocate();         // allocate the room
        reservation.getReserver().addReservation(reservation); // link reservation to reserver
        System.out.println("Reservation " + reservation.getNumber() + " created.");
    }

    // Cancel an existing reservation
    public void cancelReservation(int reservationNumber) {
        if (reservationNumber <= 0) {
            throw new IllegalArgumentException("Reservation number must be positive.");
        }

        Reservation reservation = reservations.get(reservationNumber);
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation " + reservationNumber + " does not exist.");
        }

        // Step 1: Remove from reserver
        reservation.getReserver().removeReservation(reservationNumber);

        // Step 2: Deallocate the room
        reservation.getRoom().deallocate(reservation);

        // Step 3: Remove from guest house records
        reservations.remove(reservationNumber);

        System.out.println("Reservation " + reservationNumber + " successfully canceled.");
    }
}

//main
public class Main {
    public static void main(String[] args) {
        // Create guest house, room, and reserver
        GuestHouse guestHouse = new GuestHouse("Green Villa");
        Room room101 = new Room(101);
        Reserver ali = new Reserver("Ali");

        // Create a reservation
        Reservation res1 = new Reservation(
            1,
            new Date(),
            new Date(System.currentTimeMillis() + 86400000), // +1 day
            room101,
            ali
        );

        // Add reservation to guest house
        guestHouse.addReservation(res1);

        // Cancel the reservation
        guestHouse.cancelReservation(1);
    }
}
