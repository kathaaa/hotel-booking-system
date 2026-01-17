import java.time.LocalDate;

public class Payment {
    private final int paymentId;
    private final int reservationId;
    private double amount;
    private PaymentMethod method;
    private LocalDate paymentDate;
    private PaymentStatus status;



    Payment(int paymentId, int reservationId, double amount,
            PaymentMethod method, LocalDate paymentDate, PaymentStatus status){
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
        this.status = PaymentStatus.PENDING;
    }

    //Getters
    public int getPaymentId(){
        return this.paymentId;
    }

    public int getReservationId(){
        return this.reservationId;
    }

    public double getAmount(){
        return this.amount;
    }

    public PaymentMethod getMethod(){
        return this.method;
    }

    public LocalDate getPaymentDate(){
        return this.paymentDate;
    }

    public PaymentStatus getStatus() {
        return status;
    }


    public void setPaymentStatus(PaymentStatus newStatus){
        this.status = newStatus;
    }

    //Setters if any
    public void setPaymentDate(LocalDate newPaymentDate){
        if (newPaymentDate == null) {
            throw new IllegalArgumentException("Payment date cannot be empty");
        }
        this.paymentDate = newPaymentDate;
    }


    @Override
    public String toString(){
        return "Payment id: " + paymentId +
                "\n Reservation id: " + reservationId +
                "\nAmount: " + amount +
                "\nPayment method: " + method +
                "\nPayment date: " + paymentDate +
                "\nPayment status: " + status;
    }
}
