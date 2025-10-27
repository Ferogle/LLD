package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Move;

import java.util.HashMap;

public class ColumnWinningStrategy implements WinningStrategy{

    private final HashMap<Integer, HashMap<Character, Integer>> colMap = new HashMap<>();

    @Override
    public boolean checkWinner(Board board, Move move) {
        // do the algo in O(1)
        int col = move.getCell().getCol();
        char sym = move.getPlayer().getSymbol().getSym();
        if (!colMap.containsKey(col)) {
            colMap.put(col, new HashMap<>());
        }
        HashMap<Character, Integer> innerMap = colMap.get(col);
        if (!innerMap.containsKey(sym)) {
            innerMap.put(sym, 0);
        }
        innerMap.put(sym, innerMap.get(sym)+1);

        return innerMap.get(sym) == board.getSize();
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int col = move.getCell().getCol();
        char sym = move.getPlayer().getSymbol().getSym();
        colMap.get(col).put(sym, colMap.get(col).get(sym)-1);
    }
}
