import java.util.Scanner;
public class main {
    static int numRoads;
    static int numInterval;
    static int seconds = 0;
    static boolean isSystemState = false;
    static String[] queue;
    static int size = 0;
    static int front = 0;
    static int rear = 0;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the traffic management system!");

        // validate and read number of roads
        while(true){
            System.out.println("Input the number of roads: ");
            String roads = sc.nextLine();
            try {
                if (Integer.parseInt(roads) <= 0) {
                    // must be positive integer
                    System.out.println("Error! Incorrect Input. Try again: ");
                }
                else{
                    // store valid value and initialize queue array
                    numRoads = Integer.parseInt(roads);
                    queue = new String[numRoads];
                    break;
                }
            }
            catch( NumberFormatException e){
                // handle non-integer input like "Hello"
                System.out.println("Error! Incorrect Input. Try again: ");
            }
        }

        // validate and read interval
        while(true){
            System.out.println("Input the interval: ");
            String interval = sc.nextLine();
            try {
                if (Integer.parseInt(interval) <= 0) {
                    // must be positive integer
                    System.out.println("Error! Incorrect Input. Try again: ");
                }
                else{
                    // store valid interval value
                    numInterval = Integer.parseInt(interval);
                    break;
                }
            }
            catch( NumberFormatException e){
                // handle non-integer input like "Hello"
                System.out.println("Error! Incorrect Input. Try again: ");
            }
        }

        // create background thread named QueueThread
        Thread thread = new Thread(() -> {
            while (true){
                // increment seconds every iteration
                seconds++;
                try {
                    // wait 1 second
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // every numInterval seconds, rotate the queue (move front road to rear)
                if(seconds % numInterval == 0 && size > 0) {
                    String frontRoad = queue[front];  // save front road
                    queue[front] = null;              // clear front position
                    queue[rear] = frontRoad;          // place at rear
                    front = (front + 1) % numRoads;  // advance front
                    rear = (rear + 1) % numRoads;    // advance rear
                }

                // only print system info when user is in System state
                if(isSystemState) {
                    System.out.println("! " + seconds + "s. have passed since system startup !");
                    System.out.println("! Number of roads: " + numRoads + " !");
                    System.out.println("! Interval: " + numInterval + " !");
                    System.out.println("! Press \"Enter\" to open menu !");

                    // print each road's state and time remaining
                    if (size > 0) {
                        for (int i = 0; i < size; i++) {
                            String roadName = queue[(front + i) % numRoads];
                            // time remaining for front road
                            int timeRemaining = numInterval - (seconds % numInterval);
                            if (i == 0) {
                                // front road is open
                                System.out.println("Road \"" + roadName + "\" will be open for " + timeRemaining + "s.");
                            } else {
                                // other roads are closed, each waits an additional numInterval
                                System.out.println("Road \"" + roadName + "\" will be closed for " + (timeRemaining + i * numInterval) + "s.");
                            }
                        }
                    }
                }
            }
        });
        thread.setName("QueueThread");
        // daemon thread stops automatically when main thread ends
        thread.setDaemon(true);
        thread.start();

        // main menu loop
        while(true){
            System.out.println("Menu:\n" +
                    "1. Add road\n" +
                    "2. Delete road\n" +
                    "3. Open system\n" +
                    "0. Quit");
            String option = sc.nextLine();

            if(option.equals("1")){
                // add road to queue
                if (size == numRoads){
                    // queue is at maximum capacity
                    System.out.println("The queue is full");
                }
                else {
                    System.out.println("Input the road name");
                    String roadName = sc.nextLine();
                    queue[rear] = roadName;               // place at rear
                    rear = (rear + 1) % numRoads;         // advance rear
                    size++;                               // increment counter
                    System.out.println(roadName + " added");
                }
            }

            else if(option.equals("2")){
                // delete road from front of queue
                if(size == 0){
                    // nothing to delete
                    System.out.println("The queue is empty");
                }
                else{
                    String roadName = queue[front];       // get front road name
                    queue[front] = null;                  // clear front position
                    front = (front+1)% numRoads;          // advance front
                    size--;                               // decrement counter
                    System.out.println(roadName + " deleted");
                }
            }

            else if(option.equals("3")){
                // switch to System state
                isSystemState = true;
                // wait for user to press Enter to return to menu
                sc.nextLine();
                // switch back to Menu state
                isSystemState = false;
            }

            else if(option.equals("0")){
                // exit program
                System.out.print("Bye!");
                break;
            }
            else{
                // invalid menu option
                System.out.println("Incorrect option");
            }
        }
    }
}