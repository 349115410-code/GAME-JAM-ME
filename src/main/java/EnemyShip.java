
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

                // Prevent overlapping ships
                for (int j = 0; j < i; j++) {

                    if (ships[j][0] == x &&
                        ships[j][1] == y) {

                        occupied = true;
                        break;
                    }
                }

                if (!occupied) {
                    ships[i][0] = x;
                    ships[i][1] = y;
                }

            } while (occupied);
        }
    }

    // Check for a direct hit
    public boolean isShipAt(int x, int y) {

        for (int i = 0; i < ships.length; i++) {

            if (ships[i][0] == x &&
                ships[i][1] == y) {

                return true;
            }
        }

        return false;
    }

    // Find the nearest ship inside the 5x5 area
    public double scan(int x, int y) {

        double nearestDistance = Double.MAX_VALUE;

        for (int i = 0; i < ships.length; i++) {

            int shipX = ships[i][0];
            int shipY = ships[i][1];

            int dx = shipX - x;
            int dy = shipY - y;

            // Check whether ship is inside the 5x5 area
            if (Math.abs(dx) <= 2 &&
                Math.abs(dy) <= 2) {

                // Calculate straight-line distance
                double distance = Math.sqrt(
                    Math.pow(dx, 2) +
                    Math.pow(dy, 2)
                );

                // Keep the nearest ship
                if (distance < nearestDistance) {
                    nearestDistance = distance;
                }
            }
        }

        return nearestDistance;
    }
}
