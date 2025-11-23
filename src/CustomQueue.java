public class CustomQueue {
    private RobotState[] data;
    private int front;
    private int rear;
    private int size;

    public CustomQueue(int capacity) {
        data = new RobotState[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(RobotState item) {
        if (size == data.length) {
            System.out.println("Queue is full!");
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = item;
        size++;
    }

    public RobotState dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }
        RobotState item = data[front];
        front = (front + 1) % data.length;
        size--;
        return item;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
