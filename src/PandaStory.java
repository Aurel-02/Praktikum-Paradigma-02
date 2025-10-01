/**
 * @author Aurellia Yemima Tomy (2472001)
 */
import java.util.Scanner;

public class PandaStory {
    public static void main(String[] args) {
        Panda panda1 = new Panda("po");
        Crane crane1 = new Crane("crane");
        Grasshoper grasshoper1 = new Grasshoper("grasshoper");
        Tiger tiger1 = new Tiger("tiger");
        Snake snake1 = new Snake("snake");
        Monkey mongkey1 = new Monkey ("mongkey");
        Turtle turtle1 = new Turtle("turtle");

        Scanner scan = new Scanner(System.in);
        System.out.printf("Input days for " + panda1.getName() + " to train: ");
        int days = scan.nextInt();
        for  (int i = 1; i <= days; i++) {
            System.out.println("Day " + i);
            System.out.println("1. Training with Crane");
            System.out.println("2. Training with Grasshoper");
            System.out.println("3. Training with Tiger");
            System.out.println("4. Training with Snake");
            System.out.println("5. Training with Monkey");

            System.out.printf("Choose wisely: ");
            int choice = scan.nextInt();
            if (choice == 1) {
                panda1.training(crane1);
            } else if (choice == 2) {
                panda1.training(grasshoper1);
            } else if (choice == 3) {
                panda1.training(tiger1);
            } else if (choice == 4) {
                panda1.training(snake1);
            } else if (choice == 5) {
                panda1.training(mongkey1);
            }

            int gam = (int)(Math.random()*10);
            if (gam == 1) {
                panda1.training(turtle1);
            }
        }
        panda1.showMyStatus();
    }
}
