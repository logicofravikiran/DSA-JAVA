import java.util.*;

public class Elevator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Ravi's Elevator");

        System.out.print("Enter current Floor:- ");
        int currentFloor = sc.nextInt();
        System.out.print("Enter Caller Function:- ");
        int callerFloor = sc.nextInt();

        if (currentFloor == callerFloor)
            System.out.println("Opening The Floor");
        else if (currentFloor > callerFloor) {
            goDown(callerFloor, currentFloor);
        } else {
            goUp(callerFloor, currentFloor);
        }
        sc.close();
    }

    public static void goUp(int callerFloor, int currentFloor) {
        System.out.println("Coming Up");
        for (int i = currentFloor; i <= callerFloor; i++) {
            System.out.println(i + "Going Up");
        }
        System.out.println("Opening Elevator");
    }

    public static void goDown(int callerFloor, int currentFloor) {
        System.out.println("Coming Down");
        for (int i = currentFloor; i >= callerFloor; i--) {
            System.out.println(i + "Going Down");
        }
        System.out.println("Opening Elevator");
    }
}
