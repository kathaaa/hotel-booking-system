import java.util.ArrayList;
import java.util.List;

public class PaymentManager {

    private List<Payment> payments;
    private int nextPaymentId = 1;

    PaymentManager(List<Payment> payments){
        this.payments = new ArrayList<>();
    }


}
