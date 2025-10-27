package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Move;

import java.util.HashMap;

public class RowWinningStrategy implements WinningStrategy{

    private HashMap<Integer, HashMap<Character, Integer>> rowMap = new HashMap<>();

    @Override
    public boolean checkWinner(Board board, Move move) {
        // do the algo in O(1)
        int row = move.getCell().getRow();
        char sym = move.getPlayer().getSymbol().getSym();
        if (!rowMap.containsKey(row)) {
            rowMap.put(row, new HashMap<>());
        }
        HashMap<Character, Integer> innerMap = rowMap.get(row);
        if (!innerMap.containsKey(sym)) {
            innerMap.put(sym, 0);
        }
        innerMap.put(sym, innerMap.get(sym)+1);
        System.out.println("row move "+sym+" : "+innerMap.get(sym));
        return innerMap.get(sym) == board.getSize();
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int row = move.getCell().getRow();
        char sym = move.getPlayer().getSymbol().getSym();
        rowMap.get(row).put(sym, rowMap.get(row).get(sym)-1);
    }
}
