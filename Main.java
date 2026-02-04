import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        linearQueue queue = new linearQueue(10, 10);

        char[] alpha = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        boolean running = true;
        while(running == true){
            Scanner sc = new Scanner(System.in);
            String C = sc.nextLine();
            if(C.charAt(0) =='*'){
                if(queue.isEmpty()==true){
                    System.out.println("ERROR");
                }
                else{
                    char item = queue.deQueue();
                    System.out.println(item);
                }
            }
            for(int i = 0; i<alpha.length; i++){
                if(C.charAt(0) == alpha[i]){
                    if(queue.isFull()==true){
                        queue.print();
                    }
                    else{
                        queue.enQueue(C.charAt(0));
                    }
                }
            }
            if(C.charAt(0) == '!'){
                running = false;
            }
        }
    }
}
