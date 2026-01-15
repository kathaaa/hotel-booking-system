import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GuestManager {

    private List<Guest> guests;

    GuestManager(List<Guest> guests){
        this.guests = new ArrayList<>();

    }

    public Guest registerGuest(int guestId, String name, String email, int phone){
        return new Guest(guestId,name, email, phone);
    }

    public void addGuest (Guest g){
        if(g == null){
            throw new IllegalArgumentException("Guest cannot be null");
        }
        guests.add(g);
    }

    public Optional<Guest> findGuest(int guestId){
        return guests.stream().filter(g -> g.getGuestId()
                == guestId).findFirst();
    }

    public Optional<Guest> findGuestByEmail(String email){
        if(email == null) return Optional.empty(); //in case there is not any email

        return guests.stream().filter(g -> g.getEmail().equals(email)).findFirst();
    }

    


}
