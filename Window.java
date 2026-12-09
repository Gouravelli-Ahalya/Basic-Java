import java.util.Scanner;

class Window{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int seatPerRow = sc.nextInt();
        int seatNumber = sc.nextInt();

        int total = 9 * seatPerRow;

        if ( seatNumber > total) {
            System.out.println("Invalid seat Number");
        }
        else if (seatNumber % seatPerRow == 0 ||
                 seatNumber % seatPerRow == 1) {
            System.out.println("Window seat");
        }
        else {
            System.out.println("Not a Window seat");
        }

        sc.close();
    }
}
