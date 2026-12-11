
import java.util.Random;

public class EnemyShip {

    private int[][] ships = new int[3][2];

    public EnemyShip() {

        Random random = new Random();

        // Randomly place 3 enemy ships
        for (int i = 0; i < ships.length; i++) {

            boolean occupied;

            do {
                int x = random.nextInt(11);
                int y = random.nextInt(11);

                occupied = false;

                // Check for overlapping ships
                for (int j = 0; j < i; j++) {

                    if (ships[j][0] == x &&
                        ships[j][1] == y) {

                        occupied = true;
                        break;
                    }
                }

                // Save the position
                if (!occupied) {
                    ships[i][0] = x;
                    ships[i][1] = y;
                }

            } while (occupied);
        }
    }

    // Check whether a ship occupies
    // the exact scanned square
    public boolean isShipAt(int x, int y) {

        for (int i = 0; i < ships.length; i++) {

            if (ships[i][0] == x &&
                ships[i][1] == y) {

                return true;
            }
        }

        return false;
    }

    // Count ships inside the 5x5 sonar area
    public int scan(int x, int y) {

        int detected = 0;

        for (int i = 0; i < ships.length; i++) {

            int shipX = ships[i][0];
            int shipY = ships[i][1];

            if (Math.abs(shipX - x) <= 2 &&
                Math.abs(shipY - y) <= 2) {

                detected++;
            }
        }

        return detected;
    }
}
