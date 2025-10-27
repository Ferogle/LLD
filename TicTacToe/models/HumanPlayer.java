package LLD_Casestudies.TicTacToe.models;

public class HumanPlayer extends Player{
    public HumanPlayer(int id, String name, PlayerType playerType, Symbol symbol) {
        this.id=id;
        this.name=name;
        this.playerType = playerType;
        this.symbol=symbol;
    }
}
