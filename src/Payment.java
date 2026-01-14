import java.time.LocalDate;

public class Payment {
    private final int paymentId;
    private final int reservationId;
    private double amount;
    private PaymentMethod method;
    private LocalDate paymentDate;
    private PaymentStatus status;



    Payment(int paymentId, int reservationId, double amount,
            PaymentMethod method, LocalDate paymentDate){
        if(paymentId <= 0){
            throw new IllegalArgumentException("Payment id cannot be 0 or less");
        }
        if(reservationId <= 0){
            throw new IllegalArgumentException("Reservation id cannot be 0 or less");
        }
        if(amount <= 0){
            throw new IllegalArgumentException("Amount cannot be 0");
        }
        if(method == null){
            throw new IllegalArgumentException("Payment method cannot be null");
        }
        if(paymentDate == null){
            throw new IllegalArgumentException("Payment date cannot be null");
        }
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.amount = amount;
        this.method = method;
        this.paymentDate = paymentDate;
    }

    //Getters
    



    //Setters if any


    @Override
    public String toString(){
        return "";
    }
}
