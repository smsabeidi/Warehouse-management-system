public class WarehouseSimulation implements SimulationInterface {

    private final Order[] orders;
    private final MyPriorityQueue<Order> orderQueue;
    private final MyStack<Order> returnsStack;

    private int currentMinute;
    private int nextOrderIndex;
    private int totalArrived;
    private int totalShipped;
    private int totalLate;

    public WarehouseSimulation(Order[] orders) {
        this.orders = orders;
        this.orderQueue = new MyPriorityQueue<>(new OrderComparator());
        this.returnsStack = new MyStack<>();
        this.currentMinute = 0;
        this.nextOrderIndex = 0;
        this.totalArrived = 0;
        this.totalShipped = 0;
        this.totalLate = 0;
    }

    @Override
    public void tick() {
        if (nextOrderIndex < orders.length) {
            Order newOrder = orders[nextOrderIndex];
            newOrder.setArrivalMinute(currentMinute);
            orderQueue.enqueue(newOrder);
            totalArrived++;
            nextOrderIndex++;
        }

        if (!orderQueue.isEmpty()) {
            Order shippedOrder = orderQueue.dequeue();
            totalShipped++;
            if (currentMinute > shippedOrder.getDeadlineMinute()) {
                totalLate++;
                returnsStack.push(shippedOrder);
            }
        }

        currentMinute++;
    }

    @Override
    public boolean isFinished() {
        return (nextOrderIndex >= orders.length) && orderQueue.isEmpty();
    }

    @Override
    public int getCurrentMinute() {
        return currentMinute;
    }

    @Override
    public int getTotalArrived() {
        return totalArrived;
    }

    @Override
    public int getTotalShipped() {
        return totalShipped;
    }

    @Override
    public int getTotalLate() {
        return totalLate;
    }
}