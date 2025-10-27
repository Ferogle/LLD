package LLD_Casestudies.TicTacToe.models;

import LLD_Casestudies.TicTacToe.strategies.BotPlayingStrategy;
import LLD_Casestudies.TicTacToe.strategies.BotPlayingStrategyFactory;

public class BotPlayer extends Player{
    BotDifficultyLevel difficultyLevel;
    BotPlayingStrategy botPlayingStrategy;

    public BotPlayer(int id, String name, PlayerType playerType, Symbol symbol, BotDifficultyLevel difficultyLevel) {
        this.id=id;
        this.name=name;
        this.playerType = playerType;
        this.symbol=symbol;
        this.difficultyLevel=difficultyLevel;
        this.botPlayingStrategy = BotPlayingStrategyFactory.getBotPlayingStrategy(difficultyLevel);
    }

    public BotDifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(BotDifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public Move makeMove(Board board) {
        return botPlayingStrategy.makeMove(board);
    }
}
