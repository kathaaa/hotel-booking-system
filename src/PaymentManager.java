import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PaymentManager {

    private List<Payment> payments;
    private int nextPaymentId = 1;


    PaymentManager(List<Payment> payments){
        this.payments = new ArrayList<>();
    }

    public Payment createPayment(int reservationId, double amount,
                                 PaymentMethod method){
        Payment payment = new Payment(nextPaymentId++, reservationId, amount,
                method, LocalDate.now(), PaymentStatus.PENDING);
        payments.add(payment);
        return payment;
    }

    public Optional<Payment> findPayment(int paymentId){
        return payments.stream().filter(p -> p.getPaymentId() == paymentId).findFirst();
    }

    public List<Payment> getPaymentByReservation(int reservationId){
        return payments.stream().filter(p -> p.getReservationId()
                == reservationId).collect(Collectors.toList());
    }

    public boolean processPayment(int paymentId){
        Optional<Payment> payOpt = findPayment(paymentId);

        payOpt.ifPresent(p -> p.setPaymentStatus(PaymentStatus.COMPLETED));
        return payOpt.isPresent();
    }

    public boolean refundPayment(int paymentId){
        Optional<Payment> payOpt = findPayment(paymentId);
        payOpt.ifPresent(p -> p.setPaymentStatus(PaymentStatus.REFUNDED));
        return payOpt.isPresent();
    }

    public double getTotalRevenue(){
        return payments.stream().filter(p -> p.getStatus()
                == PaymentStatus.COMPLETED).mapToDouble(Payment::getAmount).sum();
        /*we get each payment in the payment list, gets only the completed payments
        then we call the getAMount on each payment that gives a double value, and sum it up
        :: = method reference instead of p.getAmount(), just Payment::getAmount
         */
    }




}
