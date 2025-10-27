package LLD_Casestudies.TicTacToe.strategies;

import LLD_Casestudies.TicTacToe.models.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getBotPlayingStrategy(BotDifficultyLevel diffLevel) {
        if(diffLevel == BotDifficultyLevel.EASY) {
            return new EasyBotPlayingStrategy();
        }
        return null;
    }
}
