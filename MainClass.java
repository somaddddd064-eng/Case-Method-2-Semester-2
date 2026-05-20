import java.util.Scanner;

public class MainClass {
    public QueueNode queueHead = null;
    public QueueNode queueTail = null;
    public int currentQueueCounter = 1;
    public OrderNode orderHead = null;
    public OrderNode orderTail = null;

    public void addQueue(String name, String mobileNumber) {
        Buyer buyer = new Buyer(name, mobileNumber);
        QueueNode newNode = new QueueNode(currentQueueCounter, buyer);

        if (queueHead == null) {
            queueHead = queueTail = newNode;
        } else {
            queueTail.next = newNode;
            newNode.prev = queueTail;
            queueTail = newNode;
        }
        System.out.println("Queue succesfully add: " + currentQueueCounter);
        currentQueueCounter++;
    }

    public void printQueue() {
        System.out.println("=================================");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("=================================");
        System.out.printf("%-12s %-15s %-15s\n", "Number", "Name", "Number phone");
        
        if (queueHead == null) {
            System.out.println("[ Queue Empty ]");
            return;
        }

        QueueNode current = queueHead;
        while (current != null) {
            System.out.printf("%-12d %-15s %-15s\n", 
                current.queueNumber, current.buyer.name, current.buyer.mobileNumber);
            current = current.next;
        }
    }

    public void removeQueueAndMessage(int orderCode, String orderName, int price) {
        if (queueHead == null) {
            System.out.println("Nothing Queue Processed");
            return;
        }

        QueueNode servedNode = queueHead;
        Buyer buyer = servedNode.buyer;

        Order newOrder = new Order(orderCode, orderName, price);
        OrderNode newOrderNode = new OrderNode(newOrder);

        if (orderHead == null) {
            orderHead = orderTail = newOrderNode;
        } else {
            orderTail.next = newOrderNode;
            newOrderNode.prev = orderTail;
            orderTail = newOrderNode;
        }

        System.out.println(buyer.name + " ordered " + orderName);

        queueHead = queueHead.next;
        if (queueHead != null) {
            queueHead.prev = null;
        } else {
            queueTail = null;
        }
    }

    public void sortOrdersByName() {
        if (orderHead == null || orderHead.next == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            OrderNode current = orderHead;

            while (current.next != null) {
                if (current.order.orderName.compareToIgnoreCase(current.next.order.orderName) > 0) {
                    Order temp = current.order;
                    current.order = current.next.order;
                    current.next.order = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void printOrderReport() {
        sortOrdersByName();

        System.out.println("==================================================");
        System.out.println("ORDER REPORT)");
        System.out.println("==================================================");
        System.out.printf("%-15s %-20s %-15s\n", "Kode Pesanan", "Nama Pesanan", "Harga");

        if (orderHead == null) {
            System.out.println("[ nothing to order report ]");
            return;
        }

        OrderNode current = orderHead;
        int totalRevenue = 0;
        while (current != null) {
            System.out.printf("%-15d %-20s %-15d\n", 
                current.order.orderCode, current.order.orderName, current.order.price);
            totalRevenue += current.order.price;
            current = current.next;
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total income: " + totalRevenue);
        System.out.println("==================================================");
    }

    public static void main(String[] args) {
        MainClass system = new MainClass();
        Scanner input = new Scanner(System.in);

        system.addQueue("Ainra", "08224500000"); // No Antrian 1
        system.addQueue("Danra", "08224511111"); // No Antrian 2
        system.addQueue("Sanri", "08224522222"); // No Antrian 3
        System.out.println("--- Data succesfully added ---\n");

        int menuSelection;

        do {
            System.out.println("================================");
            System.out.println("ROYAL DELISH QUEUE SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Queue");
            System.out.println("2. Print Queue");
            System.out.println("3. Remove Queue and Messages");
            System.out.println("4. Order Report");
            System.out.println("0. Exit");
            System.out.print("Select menu : ");
            menuSelection = input.nextInt();
            input.nextLine(); 

            switch (menuSelection) {
                case 1:
                    System.out.print("Buyer Name : ");
                    String name = input.nextLine();
                    System.out.print("Number HP      : ");
                    String hp = input.nextLine();
                    system.addQueue(name, hp);
                    break;

                case 2:
                    system.printQueue();
                    break;

                case 3:
                    if (system.queueHead == null) {
                        System.out.println("Queue Empty.");
                        break;
                    }
                    System.out.print("Order Code : ");
                    int code = input.nextInt();
                    input.nextLine(); 
                    System.out.print("Order Name : ");
                    String orderName = input.nextLine();
                    System.out.print("Price      : ");
                    int price = input.nextInt();
                    
                    system.removeQueueAndMessage(code, orderName, price);
                    break;

                case 4:
                    system.printOrderReport();
                    break;

                case 0:
                    System.out.println("Leave program, thanks!");
                    break;

                default:
                    System.out.println("your chooise not valid!");
            }
            System.out.println(); 
        } while (menuSelection != 0);

        input.close();
    }
}