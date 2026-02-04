public class linearQueue {
    private int front;
    private int rear;
    private char[] array;
    private int maxSize;
    private int length;

    public linearQueue(int maxSize, int length) {
        this.front = front;
        array = new char[maxSize];
        this.maxSize = maxSize;
        this.rear = rear;
        front = 0;
        rear = -1;

    }

    public void enQueue(char C){
        if(isFull()==false){
            rear+=1;
            array[rear] = C;
        }
    }

    public char deQueue(){
        if(isEmpty()==false){
            front+=1;
            return array[front-1];
        }
        return '~';
    }

    public boolean isFull(){
        System.out.println(rear);
        System.out.println(maxSize);
        if(rear+1 == maxSize){
            return true;
        }
        return false;
    }

    public boolean isEmpty(){
        if(rear == front-1){
            return true;
        }
        return false;
    }

    public int length(){
        if(isEmpty()==false){
            length = 1+rear-front;
        }
        else{
            length=0;
        }
        return length;
    }

    public void print(){
        for(int i=front; i<= rear; i++){
            System.out.print(array[i]);
        }
    }
}
