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
            "You have a limited number of scans. Good luck!"
        );

        var grid = new Grid((x, y) -> {
            System.out.println("Main received: X=" + x + ", Y=" + y);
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
