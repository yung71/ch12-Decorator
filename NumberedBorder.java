package ch12.A2;

public class NumberedBorder extends Border {

    public NumberedBorder(Display display) {
        super(display);
    }

    @Override
    public int getColumns() {
        return 4 + display.getColumns();
    }

    @Override
    public int getRows() {
        return display.getRows();
    }

    @Override
    public String getRowText(int row) {

        String number = String.format("%2d| ", row + 1);
        return number + display.getRowText(row);
    }
}
