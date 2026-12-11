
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

        // Create the enemy ships
        var enemyShip = new EnemyShip();

        // Create the grid
        var grid = new Grid((x, y) -> {

            // Calculate nearby enemy ships
            int detected = enemyShip.scan(x, y);

            System.out.println(
                "SONAR: " + detected +
                " enemy ships detected nearby!"
            );

            // Check for a direct hit
            boolean hit = enemyShip.isShipAt(x, y);

            if (hit) {

                System.out.println(
                    "SONAR CONFIRMED: ENEMY SHIP HIT!"
                );

            } else {

                System.out.println(
                    "No enemy ship at this location."
                );
            }

            return hit;
        });

        var screen = new Column(10,
            title,
            welcome,
            instructions,
            scans,
            grid
        );

        show(screen);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
