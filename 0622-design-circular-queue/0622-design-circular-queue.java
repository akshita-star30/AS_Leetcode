class MyCircularQueue {
    private Node rear;
    private Node front;
    private int length;
    private int k;
    class Node{
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }
    public MyCircularQueue(int k) {
        this.k = k;
        front = null;
        rear = null;
    }
    
    public boolean enQueue(int value) {
        if(length == k){
            return false;
        }
        Node newNode = new Node(value);
        if(length == 0){
            rear = front = newNode;
        }
        else{
            rear.next = newNode;
            rear = newNode;
        }
        length++;
        return true;
    }
    
    public boolean deQueue() {
        if(length == 0){
            return false;
        }
        Node temp = front;
        front = front.next;
        temp.next = null;
        length--;
        return true;
    }
    
    public int Front() {
        if(length == 0){
            return -1;
        }
        return front.value;
    }
    
    public int Rear() {
        if(length == 0){
            return -1;
        }
        return rear.value;
    }
    
    public boolean isEmpty() {
        if(length == 0){
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
        if(length == k){
            return true;
        }
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */