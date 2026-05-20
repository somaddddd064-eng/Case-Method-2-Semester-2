public class QueueNode {
    int queueNumber;
    Buyer buyer;
    QueueNode prev;
    QueueNode next;

    public QueueNode(int queueNumber, Buyer buyer) {
        this.queueNumber = queueNumber;
        this.buyer = buyer;
        this.prev = null;
        this.next = null;
    }
}