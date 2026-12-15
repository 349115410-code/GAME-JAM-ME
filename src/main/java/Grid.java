
import zero.ui.Column;
import zero.ui.Row;
import zero.ui.Button;

interface ScanListener {
    boolean onScan(int x, int y);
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

    public Grid(ScanListener listener, EnemyShip enemyShip) {
        this(listener, new GridParts(enemyShip));
    }

    private Grid(ScanListener listener, GridParts parts) {
        super(5, makeRows(listener, parts));
        this.parts = parts;
    }

    private static Row[] makeRows(
        ScanListener listener,
        GridParts parts
    ) {

        Row[] rows = new Row[11];

        for (int y = 0; y < 11; y++) {
            rows[y] = makeRow(y, listener, parts);
        }

        return rows;
    }

    private static Row makeRow(
        int y,
        ScanListener listener,
        GridParts parts
    ) {

        Button[] rowButtons = new Button[11];

        for (int x = 0; x < 11; x++) {
            rowButtons[x] = makeButton(x, y, listener, parts);
        }

        return new Row(5, rowButtons);
    }

    private static Button makeButton(
        int x,
        int y,
        ScanListener listener,
        GridParts parts
    ) {

        Button button = new Button("~");

        parts.buttons[y][x] = button;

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
                parts.shipsFound++;

            } else {

                button.setText("O");
            }

            button.setEnabled(false);

            System.out.println(
                "Scans remaining: " + parts.scansRemaining
            );

            if (parts.shipsFound >= TOTAL_SHIPS) {

                System.out.println(
                    "VICTORY! YOU FOUND ALL ENEMY SHIPS!"
                );

                gameOver(parts);

            } else if (parts.scansRemaining <= 0) {

                System.out.println(
                    "GAME OVER! YOU USED ALL YOUR SCANS!"
                );

                gameOver(parts);
            }
        });

        return button;
    }

    // Handle the end of the game
    private static void gameOver(GridParts parts) {

        disableAllButtons(parts);
        revealShips(parts);
    }

    // Reveal every hidden enemy ship
    private static void revealShips(GridParts parts) {

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                if (parts.enemyShip.hasShipAt(x, y)) {

                    if (!parts.buttons[y][x].getText().equals("X")) {
                        parts.buttons[y][x].setText("S");
                    }
                }
            }
        }
    }

    // Disable every grid button
    private static void disableAllButtons(GridParts parts) {

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                parts.buttons[y][x].setEnabled(false);
            }
        }
    }

    // Reset the entire grid for a new game
    public void reset() {

        // Reset game counters
        // GridParts is stored in the constructor below.
        resetGrid();
    }

    private GridParts parts;

    private void resetGrid() {

        parts.scansRemaining = MAX_SCANS;
        parts.shipsFound = 0;

        for (int y = 0; y < 11; y++) {

            for (int x = 0; x < 11; x++) {

                parts.buttons[y][x].setText("~");
                parts.buttons[y][x].setEnabled(true);
            }
        }
    }
}
