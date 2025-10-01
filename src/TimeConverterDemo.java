import java.util.Scanner;

/**
 * @author Aurellia Yemima Tomy (2472001)
 */
public class TimeConverterDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===============================");
        System.out.println("      TIME CONVERTER APP");
        System.out.println("==============================");
        boolean counter = false;
        do {
            System.out.printf("Input time (second, 0 to exit): ");
            int second = sc.nextInt();
            if (second !=0){
                counter = false;
                TimeConverter timeConverter = new TimeConverter(Math.abs(second));
                System.out.println("Converted Time: " +  timeConverter.showTime());
            } else  {
                counter = true;
            }
        }while(!counter);
    }
}
