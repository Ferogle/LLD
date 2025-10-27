package LLD_Casestudies.TicTacToe.controllers;

import LLD_Casestudies.TicTacToe.models.Game;
import LLD_Casestudies.TicTacToe.models.GameState;
import LLD_Casestudies.TicTacToe.models.Player;
import LLD_Casestudies.TicTacToe.strategies.WinningStrategy;

import java.util.List;

public class GameController {
    // this class directly interacts with client
    // while the gameState is IN_PROGRESS
    // display the board
    // after game starts, you can display board initially, take input one by one, check for the winner, update the state
    // check the state

    public Game startGame(int size, List<Player> players,List<WinningStrategy> winningStrategies){
        // validations before starting the game
        return Game.getBuilder().setSize(size).setPlayers(players).setWinningStrategies(winningStrategies).build();
    }
    public void displayBoard(Game game){
        game.getBoard().display();
    }
    public GameState checkGameState(Game game){
        return game.getGameState();
    }
    public Player getWinner(Game game){
        return game.getWinner();
    }
    public void makeMove(Game game) {
        game.makeMove();
    }
    public void undoMove(Game game) {
        game.undoMove();
    }



}
