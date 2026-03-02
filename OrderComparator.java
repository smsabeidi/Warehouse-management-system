import java.util.Comparator;

public class OrderComparator implements Comparator<Order> {

    @Override
    public int compare(Order order1, Order order2) {
        int deadlineComparison = Integer.compare(order1.getDeadlineMinute(), order2.getDeadlineMinute());
        if (deadlineComparison != 0) {
            return deadlineComparison;
        }
        return Integer.compare(order1.getArrivalMinute(), order2.getArrivalMinute());
    }
}