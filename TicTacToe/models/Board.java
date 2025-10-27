package LLD_Casestudies.TicTacToe.models;
import java.util.ArrayList;
import java.util.List;

public class Board {
    int size;
    List<List<Cell>> grid;

    Board(int size) {
        this.size = size;
        this.grid = new ArrayList<>();
        for(int i=0;i<size;i++) {
            List<Cell> rowi = new ArrayList<>();
            for(int j=0;j<size;j++) {
                rowi.add(new Cell(i,j));
            }
            grid.add(rowi);
        }
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<List<Cell>> getGrid() {
        return grid;
    }

    public void setGrid(List<List<Cell>> grid) {
        this.grid = grid;
    }

    public void display() {
        for(List<Cell> row: grid) {
            for(Cell cell: row) {
                cell.display();
            }
            System.out.println();
        }
    }

    public void resetCell(Cell cell) {
        int row=cell.getRow();
        int col=cell.getCol();
        grid.get(row).get(col).reset();
    }
}
