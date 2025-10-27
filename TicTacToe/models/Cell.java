package LLD_Casestudies.TicTacToe.models;

public class Cell {

    int row;
    int col;
    CellState cellState;
    Symbol symbol;

    public Cell(int r, int c) {
        row=r;col=c;
        cellState = CellState.EMPTY;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public CellState getCellState() {
        return cellState;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public void display() {
        if(symbol == null) {
            System.out.print("| - |");
        } else {
            System.out.print("| " + symbol.getSym() + " |");
        }
    }

    public boolean isEmpty() {
        if (cellState.equals(CellState.FILLED))
            return false;
        return true;
    }

    public void reset() {
        cellState = CellState.EMPTY;
        symbol = null;
    }


}
