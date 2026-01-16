import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private final int reservationId;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int numberOfGuests;
    private double totalPrice;
    private ReservationStatus status;

    Reservation(int reservationId, Guest guest, Room room,
                LocalDate checkInDate, LocalDate checkOutDate, int numberOfGuests){
        if(reservationId <= 0){
            throw new IllegalArgumentException("Reservation Id cannot be 0 or less");
        }
        if(guest == null){
            throw new IllegalArgumentException("Guest cannot be null");
        }
        if(room == null){
            throw new IllegalArgumentException("Room cannot be null");
        }
        if(checkInDate == null){
            throw new IllegalArgumentException("Check in date cannot be null");
        }
        if(checkOutDate == null){
            throw new IllegalArgumentException("Check out date cannot be null");
        }
        if(numberOfGuests <= 0){
            throw new IllegalArgumentException("Number of guests cannot be 0 or less");
        }
        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfGuests = numberOfGuests;
        totalPrice = totalPrice;
        status = ReservationStatus.PENDING;

    }

    public int getReservationId(){
        return this.reservationId;
    }

    public Guest getGuest(){
        return this.guest;
    }

    public Room getroom(){
        return this.room;
    }

    public LocalDate getCheckInDate(){
        return this.checkInDate;
    }

    public LocalDate getCheckOutDate(){
        return this.checkOutDate;
    }

    public int getNumberOfGuests(){
        return this.numberOfGuests;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus newStatus){
        this.status = newStatus;
    }

    public void setCheckInDate(LocalDate newCheckInDate){
        if(newCheckInDate == null){
            throw new IllegalArgumentException("Check-in date cannot be empty");
        }
        this.checkInDate = newCheckInDate;
    }

    public void setCheckOutDate(LocalDate newCheckOutDate){ //in case the guest wants to check out earlier or later
        if(newCheckOutDate == null){
            throw new IllegalArgumentException("Check-out date cannot be empty");
        }
        this.checkOutDate = newCheckOutDate;
    }

    public long getNights(){
        if(!checkOutDate.isAfter(checkInDate)){
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);

    }

    @Override
    public String toString(){
        return "Reservation ID: " + reservationId +
                "\nGuest: " + guest +
                "\nNumber of guests: " + numberOfGuests +
                "\nRoom: " + room +
                "\nCheck-in date: " + checkInDate +
                "\nCheck-out date: " + checkOutDate +
                "\nTotal price for stay: " + totalPrice +
                "\nReservation status: " + status;
    }



}
