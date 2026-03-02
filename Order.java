public class Order {

    private final String id;
    private final int deadlineMinute;
    private int arrivalMinute;

    public Order(String id, int deadlineMinute) {
        this.id = id;
        this.deadlineMinute = deadlineMinute;
        this.arrivalMinute = 0;
    }

    public String getId() {
        return id;
    }

    public int getDeadlineMinute() {
        return deadlineMinute;
    }

    public int getArrivalMinute() {
        return arrivalMinute;
    }

    public void setArrivalMinute(int arrivalMinute) {
        this.arrivalMinute = arrivalMinute;
    }
}