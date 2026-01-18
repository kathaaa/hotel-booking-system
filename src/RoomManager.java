import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RoomManager {
    private List<Room> rooms;

    RoomManager(List<Room> rooms){
        this.rooms = new ArrayList<>(rooms);
    }

    public void addRoom(Room r){
        if(r == null){
            throw new IllegalArgumentException("Room cannot be null");
        }
        rooms.add(r);
    }

    public boolean removeRoom(int roomNumber){
        //int number = parseRoomNumber(roomNumber);

        return rooms.removeIf(r -> r.getRoomNumber() == roomNumber);
    }


    public Optional<Room> findRoom(int roomNumber){
        //int number = parseRoomNumber(roomNumber);

        return rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst();

    }

    public List<Room> getAllRooms(){
        return new ArrayList<>(rooms);
    }

    public List<Room> getRoomsByType(RoomType type){
        return rooms.stream().filter(r -> r.getRoomType()
                == type).collect(Collectors.toList());
    }

    //these two methods, above and below are kind of the same principle, we filter it
    //and then compare the room floor to its floor and add to the rooms list

    public List<Room> getRoomsByFloor(int floor){
        return rooms.stream().filter(r -> r.getFloor()
                == floor).collect(Collectors.toList());
    }

    public int parseRoomNumber(String roomNumber){ //a helper method to parse room number
        int number;
        try{
            number = Integer.parseInt(roomNumber);
        }
        catch(NumberFormatException e){
            throw new IllegalArgumentException("Invalid room number");
        }
        return number;
    }

    public void updateRoomStatus(int roomNumber, RoomStatus newStatus){
        //int number = parseRoomNumber(roomNumber);
        findRoom(roomNumber).ifPresent(room -> room.setStatus(newStatus));
        //using optionals, calling the findRoom method to find a room and checks if its present
        //before we get the room and update its status, we only get it if we are 100% sure the room value is present
    }

    public List<Room> getAvailableRooms(){
        return rooms.stream().filter(r -> r.getStatus()
                == RoomStatus.AVAILABLE).collect(Collectors.toList());
        //we get all available rooms in the list of rooms and compare to its status enum AVAILABLE
    }








}
