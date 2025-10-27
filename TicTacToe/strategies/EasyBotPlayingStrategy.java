package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Cell;
import LLD_Casestudies.TicTacToe.models.Move;

import java.util.List;

public class EasyBotPlayingStrategy implements BotPlayingStrategy{

    @Override
    public Move makeMove(Board board) {
        // make move in first empty cell on board - easy to identify
        for(List<Cell> row: board.getGrid()) {
            for (Cell cell: row) {
                if(cell.isEmpty()) {
                    return new Move(new Cell(cell.getRow(), cell.getCol()), null);
                }
            }
        }
        return null;
    }
}
