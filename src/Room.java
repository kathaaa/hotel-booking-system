import java.util.ArrayList;
import java.util.List;

public class Room {
    private int roomNumber;
    private int floor;
    private RoomType type;
    private RoomStatus status;
    private double pricePerNight;
    private List<String> amenities;
    private int maxOccupancy;


    Room(int roomNumber, int floor, RoomType type, double pricePerNight, List<String> amenities, RoomStatus status){

        if(roomNumber <= 0){
            throw new IllegalArgumentException("Room number cannot be less than 0");
        }
        if(floor < 0){
            throw new IllegalArgumentException("Floor cannot be less than 0");
        }

        if(type == null){
            throw new IllegalArgumentException("Type cannot be null");
        }

        if(pricePerNight <= 0){
            throw new IllegalArgumentException("Price per night cannot be less than 0");
        }

        if(amenities == null){
            throw new IllegalArgumentException("Amenities cannot be null");
        }



        this.roomNumber = roomNumber;
        this.floor = floor;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.amenities = new ArrayList<>();
        this.status = status;
        maxOccupancy = 6;
    }

    public int getRoomNumber(){
        return this.roomNumber;
    }

    public RoomStatus getStatus(){
        return this.status;
    }

    public int getFloor(){
        return this.floor;
    }

    public RoomType getRoomType(){
        return this.type;
    }

    public double getPricePerNight(){
        return pricePerNight;
    }

    public List<String> getAmenities(){
        return this.amenities;
    }

    public int getMaxOccupancy(){
        return this.maxOccupancy;
    }

    public RoomStatus setStatus(RoomStatus newStatus){
        return this.status = newStatus;
    }

    //public void setPricePerNight(double newPricePerNight){
        //if(newPricePerNight <= 0){
            //throw new IllegalArgumentException("Price cannot be less than 0");
        //}
        //this.pricePerNight = newPricePerNight;

    //}

    //public void setAmenities(List<String> newAmenities){
        //if(newAmenities == null || newAmenities.isEmpty()){
            //throw new IllegalArgumentException("Amenities cannot be empty");
        //}
        //this.amenities = new ArrayList<>(newAmenities);
    //}


    //public void checkIn(){
        //if(status != RoomStatus.AVAILABLE){
            //throw new IllegalArgumentException("Room is not available");
        //}
        //status = RoomStatus.OCCUPIED;
    //} the hotel engine will manage the check ins and such, the main control


    @Override
    public String toString(){
        return "Room Number: " + roomNumber +
                "\nFloor: " + floor +
                " \nRoom type: " + type +
                "\nRoom status: " + status +
                "\n" + "Max room occupancy: " + maxOccupancy +
                "\nAmenities: " + amenities;
    }




}
