package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Move;

import java.util.HashMap;

public class DiagonalWinningStrategy implements WinningStrategy{
    private final HashMap<Character, Integer> mainDiagMap = new HashMap<>();
    private final HashMap<Character, Integer> antiDiagMap = new HashMap<>();

    @Override
    public boolean checkWinner(Board board, Move move) {
        // do the algo in O(1)
        int posi = move.getCell().getRow();
        int posj = move.getCell().getCol();
        char sym = move.getCell().getSymbol().getSym();
        if (posi == posj) {
            if (!mainDiagMap.containsKey(sym)) {
                mainDiagMap.put(sym, 0);
            }
            mainDiagMap.put(sym, mainDiagMap.get(sym) + 1);
            return mainDiagMap.get(sym) == board.getSize();
        } else if (posi + posj == board.getSize()-1) {
            if (!antiDiagMap.containsKey(sym)) {
                antiDiagMap.put(sym, 0);
            }
            antiDiagMap.put(sym, antiDiagMap.get(sym)+1);
            return antiDiagMap.get(sym) == board.getSize();
        }
        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        char sym = move.getPlayer().getSymbol().getSym();
        if(row == col){
            mainDiagMap.put(sym, mainDiagMap.get(sym)-1);
        } else if (row + col == board.getSize()-1) {
            antiDiagMap.put(sym, antiDiagMap.get(sym)-1);
        }
    }
}
