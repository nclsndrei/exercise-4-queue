import java.util.Scanner; // import scanner for user/clerk input

public class RunnerQ {  // Property of NAVP

    static class POS {  // static class to be used in main
        private String[] queue; // stores names
        private int front;  // front index
        private int rear;   // last index
        private int size;   //current number of elements
        private int capacity;   //maximum number of elements
        
            public POS(int capacity) {   // constrcutor for capacity
                this.capacity = capacity;   // stores the capacity
                this.queue = new String[capacity];  // allocate the array
                this.front = 0; // initialize front to 0
                this.rear = -1; // initialize rear to -1 to indicate queue is empty
                this.size = 0;  // start w/ 0 elements in queue
            }
                
                public boolean isFull() {   // returns true when no more room to enqueue
                    return size == capacity;
                }

                public boolean isEmpty() {  // returns true when size is zero (empty)
                    return size == 0;
                }
                
                    public void enqueue(String name) {
                        if (isFull()) {
                            System.out.println("Queue is full! Cannot add " + name);
                            return;
                        }
                        
                        rear = (rear + 1) % capacity;   // circular increment
                        queue[rear] = name;             // place name at rear
                        size++;                         // increase size counter
                        System.out.println(name + " added to the queue.");
                    }
                    
                    public String dequeue() {
                        if (isEmpty()) {
                            return null; // caller can check for null to know queue was empty
                        }
                        
                        String removed = queue[front];  // get the front customer
                        queue[front] = null;            // return null to signal there's nothing to serve
                        front = (front + 1) % capacity; // move front forward circularly
                        size--;                         // decrease size counter
                        return removed;                 // return the removed name
                    }
                    
                        public String peek() {
                            if (isEmpty()) return null;
                                return queue[front];    // returns the front name w/o removing it
                        }

                        public void display() { // prints all waiting names in queue order
                            if (isEmpty()) {
                                System.out.println("Queue is empty!");
                                return; // if empty, will return this message
                            }
                            
                            System.out.print("Waiting customers: ");
                            for (int i = 0; i < size; i++) {
                                int idx = (front + i) % capacity;
                                System.out.print(queue[idx] + (i == size - 1 ? "" : " <- ")); // prints items in order
                            }
                            System.out.println();
                        }
                        
                            public void serveNext(Scanner sc) {
                                if (isEmpty()) {
                                    System.out.println("No customers waiting to serve.");
                                    return;
                                }

                            String customer = dequeue();
                            System.out.println("Now serving: " + customer);
                            System.out.print("Enter order for " + customer + ": ");
                            String order = sc.nextLine(); // read the full order line
                            System.out.print("How many?: ");
                            int itemNum = sc.nextInt(); // read the quantity of order
                            sc.nextLine();
                            System.out.println("Order received: " + itemNum + " " + order);
                            System.out.println(customer + "'s order completed.");

                                // if after serving there are no more customers, show the specific prompt
                                if (isEmpty()) {
                                    System.out.println("No more waiting customers, Press [T] to continue the transaction or [Q] to quit");
                                    String choice = sc.nextLine().trim().toUpperCase();
                                    if (choice.equals("Q")) {
                                        System.out.println("Quitting. Goodbye!");
                                        System.exit(0);
                                    } else {
                                        System.out.println("Continuing transactions...");
                                    }
                                }
                            }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                
        System.out.print("Enter queue capacity: ");        
        int cap = sc.nextInt();                             
        sc.nextLine(); // consume newline after nextInt()   
    
        POS q = new POS(cap);                               
    
        while (true) {                                     
            System.out.println("\n--- Clerk Menu ---");     
            System.out.println("1. Add customer");         
            System.out.println("2. Serve next customer");   
            System.out.println("3. Display waiting customers"); 
            System.out.println("4. Exit");                  
            System.out.print("Enter choice: ");             
    
            int choice = sc.nextInt();                       
            sc.nextLine(); // consume newline                
    
            switch (choice) {                               
                case 1:                                     
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();           
                    q.enqueue(name);                        
                    // optional: ask if clerk wants to serve now
                    System.out.print("Take order now for " + name + "? (Y/N): "); 
                    String yn = sc.nextLine().trim().toUpperCase();               
                    if (yn.equals("Y")) {                                    
                        q.serveNext(sc);                                     
                    }
                    break;                                                  
    
                case 2:                                                   
                    q.serveNext(sc);                                        
                    break;                                                   
    
                case 3:                                                    
                    q.display();                                            
                    break;                                                   
    
                case 4:                                                     
                    System.out.println("Exiting program. Goodbye!");        
                    sc.close();                                              
                    System.exit(0);                                          
                    break;                                                  
    
                default:                                                  
                    System.out.println("Invalid choice. Try again.");       
            } // end switch                                            
        } // end while                                                
    } // end main
}
