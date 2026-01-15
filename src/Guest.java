import java.util.ArrayList;
import java.util.List;

public class Guest {
    private final int guestId;
    private String guestName;
    private String email;
    private int phone;
    private LoyaltyTier tier;
    private double totalSpent;
    private List<String> bookingHistory;


    Guest(int guestId, String guestName, String email, int phone){
        if(guestId <= 0){
            throw new IllegalArgumentException("Guest ID cannot be 0 or less");
        }
        if(guestName == null || guestName.isBlank()){
            throw new IllegalArgumentException("Guest name cannot be null");
        }
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("Email cannot be null");
        }
        if(phone <= 0){
            throw new IllegalArgumentException("Phone cannot be 0 or less");
        }

        this.guestId = guestId;
        this.guestName = guestName;
        this.email = email;
        this.phone = phone;
        tier = LoyaltyTier.REGULAR;
        totalSpent = 0.0;
        bookingHistory = new ArrayList<>();
    }

    public int getGuestId(){
        return this.guestId;
    }

    public String getGuestNAme(){
        return this.guestName;
    }

    public String getEmail(){
        return this.email;
    }

    public LoyaltyTier getTier(){
        return this.tier;
    }

    public int getPhone(){
        return this.phone;
    }

    public double getTotalSpent(){
        return this.totalSpent;
    }

    public void setGuestName(String newGuestName){
        if(newGuestName == null || newGuestName.isBlank()){
            throw new IllegalArgumentException("Guest name cannot be empty");
        }
        this.guestName = newGuestName;
    }

    public void setEmail(String newEmail){
        if(newEmail == null || newEmail.isBlank()){
            throw new IllegalArgumentException("Email cannot be empty");
        }
        this.email = newEmail;
    }

    public void setPhone(int newPhone){
        if(newPhone <= 0){
            throw new IllegalArgumentException("Phone cannot be 0 or less");
        }
        this.phone = newPhone;
    }

    public void setTier(LoyaltyTier newTier){
        if(newTier == null){
            throw new IllegalArgumentException("Loyalty tier cannot be null");
        }
        this.tier = newTier;
    }

    public void addSpending (double amount){
        this.totalSpent += amount;
    }

    public void updateInfo(Guest updatedInfo){
        if(updatedInfo.guestName != null){
            this.guestName = updatedInfo.guestName;
        }
        if(updatedInfo.email != null){
            this.email = updatedInfo.email;
        }
        if(updatedInfo.phone != 0){
            this.phone = updatedInfo.phone;
        }

    }



    //totalSpent, loyalty tier updates and booking History should be in Guest manager class
    //all those other methods

    @Override
    public String toString(){
        return "Guest ID: " + guestId +
                "\nGuest name: " + guestName +
                "\nEmail: " + email +
                "\nPhone: " + phone +
                "\nLoyalty tier: " + tier +
                "\nTotal spent: " + totalSpent;
    }



}
