
import zero.ui.Column;
import zero.ui.Row;
import zero.ui.Button;

interface ScanListener {
    void onScan(int x, int y);
}

public class Grid extends Column {

    public Grid(ScanListener listener) {
        super(5, makeRows(listener));
    }

    public static Row[] makeRows(ScanListener listener) {
        Row[] rows = new Row[11];

        for (int i = 0; i < 11; i++) {
            rows[i] = makeRow(i, listener);
        }

        return rows;
    }

    public static Row makeRow(int y, ScanListener listener) {
        Button[] buttons = new Button[11];

        for (int x = 0; x < 11; x++) {
            buttons[x] = makeButton(x, y, listener);
        }

        return new Row(5, buttons);
    }

    public static Button makeButton(
        int x, int y, ScanListener listener
    ) {
        Button button = new Button("~");

        button.onClick(() -> {
            button.setText("O");
            button.setEnabled(false);

            if (listener != null) {
                listener.onScan(x, y);
            }
        });

        return button;
    }
}
