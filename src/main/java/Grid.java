
import zero.ui.Column;
import zero.ui.Row;
import zero.ui.Button;

interface ScanListener {
    boolean onScan(int x, int y);
}

interface GameUpdateListener {
    void onUpdate(
        int scansRemaining,
        int shipsFound,
        boolean gameOver,
        boolean victory
    );
}

public class Grid extends Column {

    private static final int MAX_SCANS = 15;
    private static final int TOTAL_SHIPS = 3;

    private static class GridParts {

        Button[][] buttons = new Button[11][11];

        int scansRemaining = MAX_SCANS;
        int shipsFound = 0;

        EnemyShip enemyShip;

        GridParts(EnemyShip enemyShip) {
            this.enemyShip = enemyShip;
        }
    }

    private GridParts parts;
    private GameUpdateListener updateListener;

    public Grid(ScanListener listener, EnemyShip enemyShip) {
        this(listener, enemyShip, null);
    }

    public Grid(
        ScanListener listener,
        EnemyShip enemyShip,
        GameUpdateListener updateListener
    ) {
        this(listener, new GridParts(enemyShip), updateListener);
    }

    private Grid(
        ScanListener listener,
        GridParts parts,
        GameUpdateListener updateListener
    ) {
        super(5, makeRows(listener, parts, updateListener));

        this.parts = parts;
        this.updateListener = updateListener;
    }

    private static Row[] makeRows(
        ScanListener listener,
        GridParts parts,
        GameUpdateListener updateListener
    ) {

        Row[] rows = new Row[11];

        for (int y = 0; y < 11; y++) {
            rows[y] = makeRow(y, listener, parts, updateListener);
        }

        return rows;
    }

    private static Row makeRow(
        int y,
        ScanListener listener,
        GridParts parts,
        GameUpdateListener updateListener
    ) {

        Button[] rowButtons = new Button[11];

        for (int x = 0; x < 11; x++) {
            rowButtons[x] = makeButton(
                x, y, listener, parts, updateListener
            );
        }

        return new Row(5, rowButtons);
    }

    // =========================
    // BUTTON STYLING
    // =========================

    private static void styleButton(Button button, String type) {

        String colour;

        if (type.equals("empty")) {
            colour = "#12394D";
        } else if (type.equals("scanned")) {
            colour = "#087E91";
        } else if (type.equals("hit")) {
            colour = "#C62838";
        } else {
            colour = "#D97706";
        }

        button.fxNode().setStyle(
            "-fx-background-color: " + colour + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 5px;" +
            "-fx-border-color: " + colour + ";" +
            "-fx-border-radius: 5px;" +
            "-fx-border-width: 2px;" +
            "-fx-opacity: 1.0;"
        );
    }

    // =========================
    // CREATE GRID BUTTON
    // =========================

    private static Button makeButton(
        int x,
        int y,
        ScanListener listener,
        GridParts parts,
        GameUpdateListener updateListener
    ) {

        Button button = new Button("~");

        parts.buttons[y][x] = button;

        styleButton(button, "empty");

        button.onClick(() -> {

            if (parts.scansRemaining <= 0 ||
                parts.shipsFound >= TOTAL_SHIPS) {
                return;
            }

            parts.scansRemaining--;

            boolean hit = false;

            if (listener != null) {
                hit = listener.onScan(x, y);
            }

            if (hit) {
                button.setText("X");
                styleButton(button, "hit");
                parts.shipsFound++;

            } else {
                button.setText("O");
                styleButton(button, "scanned");
            }

            button.setEnabled(false);

            boolean victory = parts.shipsFound >= TOTAL_SHIPS;

            boolean gameOver =
                victory || parts.scansRemaining <= 0;

            if (gameOver) {
                gameOver(parts);
            }

            if (updateListener != null) {
                updateListener.onUpdate(
                    parts.scansRemaining,
                    parts.shipsFound,
                    gameOver,
                    victory
                );
            }

            System.out.println(
                "Scans remaining: " + parts.scansRemaining
            );

            if (victory) {

                System.out.println(
                    "VICTORY! YOU FOUND ALL ENEMY SHIPS!"
                );

            } else if (gameOver) {

                System.out.println(
                    "GAME OVER! YOU USED ALL YOUR SCANS!"
                );
            }
        });

        return button;
    }

    // =========================
    // GAME OVER
    // =========================

    private static void gameOver(GridParts parts) {

        disableAllButtons(parts);
        revealShips(parts);
    }

    private static void revealShips(GridParts parts) {

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                if (parts.enemyShip.hasShipAt(x, y)) {

                    if (!parts.buttons[y][x].getText().equals("X")) {

                        parts.buttons[y][x].setText("S");

                        styleButton(
                            parts.buttons[y][x],
                            "revealed"
                        );
                    }
                }
            }
        }
    }

    private static void disableAllButtons(GridParts parts) {

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                parts.buttons[y][x].setEnabled(false);
            }
        }
    }

    // =========================
    // RESET
    // =========================

    public void reset() {

        parts.scansRemaining = MAX_SCANS;
        parts.shipsFound = 0;

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                Button button = parts.buttons[y][x];

                button.setText("~");
                styleButton(button, "empty");
                button.setEnabled(true);
            }
        }

        if (updateListener != null) {
            updateListener.onUpdate(
                MAX_SCANS,
                0,
                false,
                false
            );
        }
    }
}
