
import zero.ui.Label;
import zero.ui.Column;
import zero.App;
import zero.ui.Button;
import zero.ui.Row;
import javafx.scene.Node;
import javafx.scene.control.Labeled;
import zero.Sound;

public class Main extends App {

    @Override
    public void settings() {
        padding(20);
        size(900, 750);
    }

    @Override
    public void setup() {

        // =========================
        // HEADER
        // =========================

        var title = new Label("SONAR: THE HUNT");
        var subtitle = new Label("NAVAL DEFENCE SYSTEM");
        var welcome = new Label("Welcome, Captain!");
        var instructions = new Label(
            "Locate and destroy all 3 enemy ships using your sonar."
        );
        
        title.fxNode().setStyle(
            "-fx-text-fill: #36D6E5;" +
            "-fx-font-size: 32px;" +
            "-fx-font-weight: bold;"
        );

        subtitle.fxNode().setStyle(
            "-fx-text-fill: #00AFA0;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;"
        );

        welcome.fxNode().setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 16px;"
        );

        instructions.fxNode().setStyle(
            "-fx-text-fill: #91AEBB;" +
            "-fx-font-size: 13px;"
        );

        var header = new Column(5,
            subtitle,
            title,
            welcome,
            instructions
        );

        header.fxNode().setStyle(
            "-fx-background-color: #071522;"
        );


        // =========================
        // ENEMY SHIPS AND GRID
        // =========================

        var enemyShip = new EnemyShip();
        var sonarSound = loadSound("/SonarAudio/Sonar-audio.wav");
        var hitSound = loadSound("/SonarAudio/Hit-audio.wav");
        sonarSound.setVolume(0);
        hitSound.setVolume(0);
        sonarSound.play();
        hitSound.play();
        sonarSound.setVolume(1);
        hitSound.setVolume(1);

        var sonarReadout = new Label("AWAITING SONAR SCAN...");

        var statusLabel = new Label("STATUS: READY");

        var scansTitle = new Label("SCANS REMAINING");
        var scansLabel = new Label("15");

        var shipsTitle = new Label("SHIPS DESTROYED");
        var shipsLabel = new Label("0/3");

        var grid = new Grid((x, y) -> {

            boolean hit = enemyShip.isShipAt(x, y);

            if (hit) {
                hitSound.play();

                sonarReadout.setText(
                    "DIRECT HIT! ENEMY SHIP DESTROYED!"
                );

                System.out.println(
                    "DIRECT HIT! ENEMY SHIP DESTROYED!"
                );

            } else {
                sonarSound.play();
                double distance = enemyShip.scan(x, y);

                if (distance == Double.MAX_VALUE) {

                    sonarReadout.setText(
                        "SONAR: NO CONTACT"
                    );

                    System.out.println(
                        "SONAR: OUT OF RANGE!"
                    );

                } else {

                    String result =
                        "ENEMY DETECTED: " +
                        String.format("%.2f", distance) +
                        " SQUARES AWAY";

                    sonarReadout.setText(result);

                    System.out.println(
                        "SONAR: ENEMY DETECTED! " +
                        String.format("%.2f", distance) +
                        " squares away."
                    );
                }
            }

            return hit;

        }, enemyShip, (scans, ships, gameOver, victory) -> {

            scansLabel.setText(
                String.valueOf(scans)
            );

            shipsLabel.setText(
                ships + "/3"
            );


            if (victory) {

                statusLabel.setText("STATUS: VICTORY!");

            } else if (gameOver) {

                statusLabel.setText("STATUS: GAME OVER");

            } else {

                statusLabel.setText("STATUS: ACTIVE");
            }
        });


        // =========================
        // MISSION INFORMATION
        // =========================

        var missionTitle = new Label(
            "MISSION STATUS"
        );

        var sonarTitle = new Label(
            "SONAR READOUT"
        );

        missionTitle.fxNode().setStyle(
            "-fx-text-fill: #36D6E5;" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;"
        );

        sonarTitle.fxNode().setStyle(
            "-fx-text-fill: #36D6E5;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;"
        );

        scansTitle.fxNode().setStyle(
            "-fx-text-fill: #91AEBB;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;"
        );

        scansLabel.fxNode().setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;"
        );

        shipsTitle.fxNode().setStyle(
            "-fx-text-fill: #91AEBB;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;"
        );

        shipsLabel.fxNode().setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;"
        );

        statusLabel.fxNode().setStyle(
            "-fx-text-fill: #00AFA0;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        sonarReadout.fxNode().setStyle(
            "-fx-text-fill: #91E8F0;" +
            "-fx-font-size: 13px;"
        );

        var missionPanel = new Column(12,
            missionTitle,

            scansTitle,
            scansLabel,

            shipsTitle,
            shipsLabel,

            statusLabel
        );

        missionPanel.fxNode().setStyle(
            "-fx-background-color: #102A3A;" +
            "-fx-padding: 15px;"
        );


        var sonarPanel = new Column(10,
            sonarTitle,
            sonarReadout
        );

        sonarPanel.fxNode().setStyle(
            "-fx-background-color: #102A3A;" +
            "-fx-padding: 15px;"
        );


        // =========================
        // MAIN GAME LAYOUT
        // =========================

        var gameArea = new Row(20,
            grid,
            missionPanel
        );


        // =========================
        // RESTART BUTTON
        // =========================

        var restartButton = new Button(
            "RESTART MISSION"
        );

        restartButton.fxNode().setStyle(
            "-fx-background-color: #07566A;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        restartButton.onClick(() -> {

            enemyShip.reset();

            grid.reset();

            scansLabel.setText(
                "15"
            );

            shipsLabel.setText(
                "0/3"
            );

            statusLabel.setText(
                "STATUS: READY"
            );

            sonarReadout.setText(
                "AWAITING SONAR SCAN..."
            );

            System.out.println("NEW GAME STARTED!");
        });


        // =========================
        // COMPLETE SCREEN
        // =========================

        var screen = new Column(18,
            header,
            gameArea,
            sonarPanel,
            restartButton
        );

        screen.fxNode().setStyle(
            "-fx-background-color: #071522;"
        );

        show(screen);
    }


    public static void main(String[] args) {
        launch(args);
    }
}
