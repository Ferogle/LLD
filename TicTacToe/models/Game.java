package LLD_Casestudies.TicTacToe.models;
import LLD_Casestudies.TicTacToe.strategies.WinningStrategy;

import java.util.*;

public class Game {
    private Board board;
    private List<Player> players;
    private Player winner;
    private int nextPlayerIndex;
    private List<Move> moves;
    private GameState gameState;
    // winning strategies
    private List<WinningStrategy> winningStrategies;

    private Game(GameBuilder gameBuilder) {

        this.board = new Board(gameBuilder.size);
        this.players = gameBuilder.players;
        winningStrategies = gameBuilder.winningStrategies;
        moves = new ArrayList<>();
        winner = null;
        gameState=GameState.IN_PROGRESS;
        nextPlayerIndex = 0;

    }

    public List<WinningStrategy> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public static GameBuilder getBuilder() {
        return new GameBuilder();
    }

    public boolean validateMove(Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        if (row < 0 || row >= board.getSize() || col < 0 || col >= board.getSize()) {
            return false;
        }
        return board.getGrid().get(row).get(col).getCellState().equals(CellState.EMPTY);
    }

    public boolean checkWinner(Move move) {
        // we might have multiple ways of winning. So we need to check each strategy
        for(WinningStrategy winningStrategy: winningStrategies) {
            if(winningStrategy.checkWinner(board, move))
                return true;
        }
        return false;
    }

    public void makeMove() {
        Player currentPlayer = players.get(nextPlayerIndex);
        System.out.println("player "+currentPlayer.symbol.getSym());
        System.out.println("Player "+nextPlayerIndex+ " move");
        Move move = currentPlayer.makeMove(board);
        if(!validateMove(move)) {
            System.out.println("Invalid move! Please retry again!");
            return;
        }
        int row=move.getCell().getRow();
        int col=move.getCell().getCol();
        Cell cellToChange = board.getGrid().get(row).get(col);
        cellToChange.setCellState(CellState.FILLED);
        cellToChange.setSymbol(currentPlayer.getSymbol());
        move.setCell(cellToChange);
        move.setPlayer(currentPlayer);
        moves.add(move);
        nextPlayerIndex++;
        nextPlayerIndex %= players.size();

        // we need to confirm if there is a winner
        if (checkWinner(move)) {
            setWinner(currentPlayer);
            setGameState(GameState.SUCCESS);
        } else if (moves.size() == board.getSize()*board.getSize()) {
            setWinner(null);
            setGameState(GameState.DRAW);
        }
    }

    public void undoMove() {
        if (moves.isEmpty()) {
            System.out.println("Make atleast 1 move to undo");
        }
        Move lastMove = moves.getLast();
        moves.removeLast();
        board.resetCell(lastMove.getCell());
        nextPlayerIndex--;
        nextPlayerIndex = (nextPlayerIndex + players.size()) % players.size();
        for(WinningStrategy strategy: winningStrategies) {
            strategy.handleUndo(board, lastMove);
        }
        setGameState(GameState.IN_PROGRESS);
        setWinner(null);
    }


    public static class GameBuilder {

        int size;
        List<WinningStrategy> winningStrategies;
        List<Player> players;

        public GameBuilder setSize(int size) {
            this.size = size;
            return this;
        }

        public GameBuilder setWinningStrategies(List<WinningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public GameBuilder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public void validator() {
            if(players.size()!=size-1) {
                throw new RuntimeException("Invalid Players count");
            }
            int botCount = 0;
            for(Player player: players) {
                if (player.playerType == PlayerType.BOT) {
                    botCount++;
                }
            }
            if(botCount > 1) {
                throw new RuntimeException("Only 1 bot is allowed");
            }
            Set<Character> hashSet = new HashSet<>();
            for(Player player: players) {
                if (hashSet.contains(player.getSymbol().getSym())) {
                    throw new RuntimeException("Each player should have unique symbol");
                }
            }
        }

        public Game build() {
            return new Game(this);
        }

    }
}
