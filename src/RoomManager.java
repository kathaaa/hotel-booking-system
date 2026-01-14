import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RoomManager {
    private List<Room> rooms;

    RoomManager(List<Room> rooms){
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room r){
        if(r == null) return;
        rooms.add(r);
    }

    public boolean removeRoom(String roomNumber){
        int number = parseRoomNumber(roomNumber);

        return rooms.removeIf(r -> r.getRoomNumber() == number);
    }

    public void checkIn(RoomStatus status) {
        if (status != RoomStatus.AVAILABLE) {
            throw new IllegalArgumentException("Room is not available");
        }
        status = RoomStatus.OCCUPIED;
    }

    public void checkOut(RoomStatus status){
        if (status != RoomStatus.OCCUPIED){
            throw new IllegalArgumentException("Room is not occupied");
        }
        status = RoomStatus.AVAILABLE;

    }

    public Optional<Room> findRoom(String roomNumber){
        int number = parseRoomNumber(roomNumber);

        for(Room r : rooms){
            if(r.getRoomNumber() == number){
                return Optional.of(r);
            }

        }
        return Optional.empty();
    }

    public List<Room> getAllRooms(){
        return new ArrayList<>(rooms);
    }

    public List<Room> getRoomsByType(RoomType type){
        return rooms.stream().filter(r -> r.getRoomType()
                == type).collect(Collectors.toList());
    }

    public List<Room> getRoomByFloor(int floor){
        return rooms.stream().filter(r -> r.getFloor()
                == floor).collect(Collectors.toList());
    }

    private int parseRoomNumber(String roomNumber){ //a helper method to parse room number
        int number;
        try{
            number = Integer.parseInt(roomNumber);
        }
        catch(NumberFormatException e){
            throw new IllegalArgumentException("Invalid room number");
        }
        return number;
    }

    public void updateRoomStatus(String roomNumber, RoomStatus newStatus){
        if(newStatus == null){
            throw new IllegalArgumentException("Room status cannot be null");
        }
        int number = parseRoomNumber(roomNumber);

        Room room = rooms.stream().filter(r -> r.getRoomNumber()
                == number).findFirst().orElseThrow(()-> new IllegalArgumentException("Room not found"));

    }

    public List<Room> getAvailableRooms(){
        return rooms.stream().filter(r -> r.getStatus()
                == RoomStatus.AVAILABLE).collect(Collectors.toList());
    }






}
