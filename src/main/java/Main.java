
import zero.ui.Label;
import zero.ui.Column;
import zero.App;

public class Main extends App {

    @Override
    public void settings() {
        padding(20);
    }

    @Override
    public void setup() {

        var title = new Label("SONAR: THE HUNT");

        var welcome = new Label("Welcome, Captain!");

        var instructions = new Label(
            "Find the hidden enemy ships using your sonar."
        );

        var scans = new Label(
            "You have 15 scans. Find all 3 enemy ships!"
        );

        var details = new Label("Detects in a 5x5 grid. If a ship is not present, it does not detect.");

        // Create the enemy ships
        var enemyShip = new EnemyShip();

        // Create the grid
        var grid = new Grid((x, y) -> {

            // Check for a direct hit
            boolean hit = enemyShip.isShipAt(x, y);

            if (hit) {

                System.out.println(
                    "DIRECT HIT! ENEMY SHIP DESTROYED!"
                );

            } else {

                // Get nearest ship distance
                double distance = enemyShip.scan(x, y);

                if (distance == Double.MAX_VALUE) {

                    System.out.println(
                        "SONAR: OUT OF RANGE!"
                    );

                } else {

                    System.out.println(
                        "SONAR: ENEMY DETECTED! " +
                        String.format("%.2f", distance) +
                        " squares away."
                    );
                }
            }

            return hit;
        });

        var screen = new Column(10,
            title,
            welcome,
            instructions,
            scans,
            details,
            grid
        );

        show(screen);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
