package LLD_Casestudies.TicTacToe;

import LLD_Casestudies.TicTacToe.controllers.GameController;
import LLD_Casestudies.TicTacToe.models.*;
import LLD_Casestudies.TicTacToe.strategies.ColumnWinningStrategy;
import LLD_Casestudies.TicTacToe.strategies.DiagonalWinningStrategy;
import LLD_Casestudies.TicTacToe.strategies.RowWinningStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Client {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        GameController gameController = new GameController();
        int size = 3;
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer(1,"Srikar", PlayerType.HUMAN, new Symbol('O')));
        players.add(new BotPlayer(2,"Bot1", PlayerType.BOT, new Symbol('X'), BotDifficultyLevel.EASY));
        Game game=gameController.startGame(size, players, List.of(new RowWinningStrategy(), new ColumnWinningStrategy(), new DiagonalWinningStrategy()));
        while (gameController.checkGameState(game).equals(GameState.IN_PROGRESS)) {
            gameController.makeMove(game);
            gameController.displayBoard(game);
            System.out.println("Do you want undo last move? [Y/N]");
            char undoInp = sc.next().charAt(0);
            if (undoInp == 'Y') {
                gameController.undoMove(game);
                System.out.println("Undo is successful");
                gameController.displayBoard(game);
            }
        }

        if(gameController.checkGameState(game).equals(GameState.SUCCESS)) {
            System.out.println("We have a winner!");
            System.out.println(gameController.getWinner(game));
        } else if(gameController.checkGameState(game).equals(GameState.DRAW)) {
            System.out.println("Game results in a draw");
        }

    }
}
