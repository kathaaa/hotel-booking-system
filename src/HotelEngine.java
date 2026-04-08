import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class HotelEngine {

    private RoomManager roomManager;
    private ReservationManager reservationManager;
    private GuestManager guestManager;
    private PaymentManager paymentManager;


    /*Hotel engine is the coordinator, no new data here, it uses its managers to give the data
    * this class makes it all combine and flow*/
    HotelEngine(RoomManager roomManager, ReservationManager reservationManager
            , GuestManager guestManager, PaymentManager paymentManager){
        this.roomManager = roomManager;
        this.reservationManager = reservationManager;
        this.guestManager = guestManager;
        this.paymentManager = paymentManager;
    }

    public List<Room> searchAvailableRooms(LocalDate checkInDate, LocalDate checkOutDate, RoomType type){
        List<Room> availableRooms = roomManager.getAvailableRooms(); /*getting available rooms from the method
        get available rooms in room manager class*/

        return availableRooms.stream().filter(r -> r.getRoomType() == type)
                .filter(r -> reservationManager.isRoomAvailableForDates
                        (r.getRoomNumber(),checkInDate, checkOutDate)).collect(Collectors.toList());
    }

    public Reservation bookRoom(Guest guest, Room room, LocalDate checkInDate,
                                LocalDate checkOutDate, int numberOfGuests){

        //if the room is not available for the dates, returns null
        if(!reservationManager.isRoomAvailableForDates(room.getRoomNumber(), checkInDate, checkOutDate)){
            return null;
        }

        Reservation reservation = reservationManager.createReservation(guest,
                room, checkInDate, checkOutDate, numberOfGuests);


        //Update room status to reserved, only occupied when the guest checks in
        roomManager.updateRoomStatus(room.getRoomNumber(), RoomStatus.RESERVED);

        return reservation;
    }

    public boolean checkIn(int reservationId){

        Optional<Reservation> optRes = reservationManager.findReservation(reservationId);

        //we validate first
        if(optRes.isEmpty()){
            return false;
        }

        Reservation reservation = optRes.get();

        reservationManager.updateReservationStatus(reservationId, ReservationStatus.CHECKED_IN);

        int roomNumber = reservation.getRoom().getRoomNumber();
        roomManager.updateRoomStatus(roomNumber, RoomStatus.OCCUPIED);
        return true;


    }

    public Payment checkOut(int reservationId, double amount, PaymentMethod method){
        Optional<Reservation> resOpt = reservationManager.findReservation(reservationId);

        if(resOpt.isEmpty()){
            return null;
        }
        Reservation reservation = resOpt.get();

        Payment payment = paymentManager.createPayment(reservationId, amount, method);
        paymentManager.

        

    }

}
