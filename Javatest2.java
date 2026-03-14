public class Javatest2 {
    public static void main(String[] args) {

        int rows = 5;

        for (int r = 1; r <= rows; r++) {

            for (int space = 1; space <= rows - r; space++) {
                System.out.print(" ");
            }

            for (int up = 1; up <= r; up++) {
                System.out.print(up);
            }

            for (int down = r - 1; down >= 1; down--) {
                System.out.print(down);
            }

            System.out.println();
        }
    }
}