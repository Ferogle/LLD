package LLD_Casestudies.TicTacToe.models;

import java.util.Scanner;

public abstract class Player {
    int id;
    String name;
    PlayerType playerType;
    Symbol symbol;
    private Scanner sc = new Scanner(System.in);

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public void setPlayerType(PlayerType playerType) {
        this.playerType = playerType;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Move makeMove(Board board) {
        System.out.println("Please enter the row where you want to place the symbol\n");
        int r = sc.nextInt();
        System.out.println("Please enter the col where you want to place the symbol\n");
        int c = sc.nextInt();
        return new Move(new Cell(r,c), this);
    }
}
