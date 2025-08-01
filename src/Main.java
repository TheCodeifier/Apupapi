class Order {
    private String status;

    public boolean isProcessable() {
        return true;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}

class OrderStatusManager {
    public void changeStatus(Order order, String newStatus) {
        if (!order.isProcessable()) {
            System.out.println("Kan order niet verwerken naar status: " + newStatus);
            return;
        }

        order.setStatus(newStatus);
        System.out.println("Orderstatus gewijzigd naar: " + newStatus);
    }
}

class OrderController {
    private final OrderStatusManager manager = new OrderStatusManager();

    public void annuleerOrder(Order order) {
        manager.changeStatus(order, "geannuleerd");
    }
}

class VerzendService {
    private final OrderStatusManager manager = new OrderStatusManager();

    public void verzendOrder(Order order) {
        manager.changeStatus(order, "verzonden");
    }
}

class RetourService {
    private final OrderStatusManager manager = new OrderStatusManager();

    public void retourneerOrder(Order order) {
        manager.changeStatus(order, "geretourneerd");
    }
}

class Main {
    public static void main(String[] args) {
        Order order = new Order();

        OrderController controller = new OrderController();
        controller.annuleerOrder(order); 

        VerzendService verzendService = new VerzendService();
        verzendService.verzendOrder(order);

        RetourService retourService = new RetourService();
        retourService.retourneerOrder(order);
    }
}

