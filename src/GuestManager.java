import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GuestManager {

    private List<Guest> guests;
    private int nextGuestId = 1;

    GuestManager(List<Guest> guests){
        this.guests = new ArrayList<>();

    }

    public Guest registerGuest(String name, String email, int phone){
        Guest guest = new Guest(nextGuestId++,name, email, phone);
        guests.add(guest);
        return guest;
    }


    public Optional<Guest> findGuest(int guestId){
        return guests.stream().filter(g -> g.getGuestId()
                == guestId).findFirst(); //find first meaning, the first guest that matches the filters
    }

    public Optional<Guest> findGuestByEmail(String email){
        if(email == null) return Optional.empty(); //in case there is not any email

        return guests.stream().filter(g -> g.getEmail().equals(email)).findFirst();
    }

    public List<Guest> getAllGuests(){
        return new ArrayList<>(guests); //returns a copy
    }

    public void updateGuestInfo(int guestId, Guest updatedInfo){
        findGuest(guestId).ifPresent(g -> g.updateInfo(updatedInfo));
    }

    public void updateLoyaltyTier(LoyaltyTier newTier, int guestId){
        findGuest(guestId).ifPresent(g -> g.setTier(newTier));
    }

    public void addTotalSpent(int guestId, double amount){
        findGuest(guestId).ifPresent(g -> g.addSpending(amount));
    }


}
