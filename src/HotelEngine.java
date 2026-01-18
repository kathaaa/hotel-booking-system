import java.time.LocalDate;
import java.util.List;

public class HotelEngine {

    private RoomManager roomManager;
    private ReservationManager reservationManager;
    private GuestManager guestManager;
    private PaymentManager paymentManager;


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

        return availableRooms.stream().filter()
    }
}
