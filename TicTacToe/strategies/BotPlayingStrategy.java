package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.Board;
import LLD_Casestudies.TicTacToe.models.Move;

public interface BotPlayingStrategy {
    public Move makeMove(Board board);
}
