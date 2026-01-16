import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReservationManager {

    private List<Reservation> reservations;
    private int nextReservationId = 1; //to auto generate id's

    ReservationManager(List<Reservation> reservations){
        this.reservations = new ArrayList<>();
    }

    public Reservation createReservation( Guest guest,
                                         Room room, LocalDate checkInDate,
                                         LocalDate checkOutDate, int numberOfGuests ){
        Reservation reservation = new Reservation(nextReservationId++,
                guest, room, checkInDate, checkOutDate, numberOfGuests);

        reservations.add(reservation);
        return reservation;
    }

    public Optional<Reservation> findReservation(int reservationId){
        return reservations.stream().filter(r -> r.getReservationId()
                == reservationId).findFirst();
    }

    public List<Reservation> getReservationsByGuest(int guestId){
        return reservations.stream().filter(r -> r.getGuest().getGuestId()
                == guestId).collect(Collectors.toList());
        /*We want the reservations that belongs to the guest, and then we
        get the guest and the guestId and add to the list
         */

    }

    public List<Reservation> getAllReservations(){
        return new ArrayList<>(reservations); //returns a copy
    }

    public List<Reservation> getActiveReservations(){
        return reservations.stream().filter(r -> r.getStatus()
                == ReservationStatus.CHECKED_IN).collect(Collectors.toList());
    }

    public boolean cancelReservation(int reservationId){
        Optional<Reservation> resOpt = findReservation(reservationId);

        resOpt.ifPresent(r -> r.setStatus(ReservationStatus.CANCELLED));
        return resOpt.isPresent();
    }

    public void updateReservationStatus(int reservationId, ReservationStatus newStatus){
        findReservation(reservationId).ifPresent(r -> r.setStatus(newStatus));
    }


    //Helper method to check dates overlap
    private boolean datesOverlap(LocalDate start1, LocalDate end1, LocalDate start2, LocalDate end2){
        return !start1.isAfter(end2) && !end1.isBefore(start2);
        /*return true if no reservation overlaps (room is available)
        and returns false if reservation overlaps (room is booked)
         */
    }

    public boolean isRoomAvailableForDates(int roomNumber, LocalDate checkInDate, LocalDate checkOutDate){
        return reservations.stream().filter(r -> r.getroom().getRoomNumber()
                == roomNumber).filter(r -> r.getStatus()
                != ReservationStatus.CANCELLED).filter(r -> r.getStatus()
                != ReservationStatus.CHECKED_OUT).noneMatch(r ->
                datesOverlap(r.getCheckInDate(), r.getCheckOutDate(), checkInDate, checkOutDate));



    }
    








}
