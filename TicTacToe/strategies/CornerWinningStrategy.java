package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Move;

import java.util.HashMap;

public class CornerWinningStrategy implements WinningStrategy{

    private static final int NUM_OF_CORNERS = 4;
    private final HashMap<Character, Integer> cornerMap = new HashMap<>();

    public boolean checkCorner(int row, int col, int size) {
        if(row == 0 && col == 0)
            return true;
        if (row == 0 && col == size-1)
            return true;
        if(row == size-1 && col == 0)
            return true;
        if(row == size-1 && col == size-1)
            return true;
        return false;
    }
    @Override
    public boolean checkWinner(Board board, Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        char sym = move.getPlayer().getSymbol().getSym();
        if(checkCorner(row, col, board.getSize())) {
            if(!cornerMap.containsKey(sym)) {
                cornerMap.put(sym, 0);
            }
            return cornerMap.get(sym) == board.getSize();
        }
        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        char sym = move.getPlayer().getSymbol().getSym();
        if (checkCorner(row, col, board.getSize())) {
            cornerMap.put(sym, cornerMap.get(sym) - 1);
        }
    }
}
