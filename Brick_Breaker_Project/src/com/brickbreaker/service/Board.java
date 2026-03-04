package com.brickbreaker.service;
import com.brickbreaker.model.*;

public class Board {
	private final int SIZE = 7;
    private Cell[][] grid;

    public Board() {
        grid = new Cell[SIZE][SIZE];
        initialize();
    }

    private void initialize() {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                    grid[i][j] = new Cell(CellType.WALL);
                } else {
                    grid[i][j] = new Cell(CellType.EMPTY);
                }
            }
        }

        // Ground
        grid[6][1] = new Cell(CellType.GROUND);
        grid[6][2] = new Cell(CellType.GROUND);
        grid[6][4] = new Cell(CellType.GROUND);
        grid[6][5] = new Cell(CellType.GROUND);

        // Bricks
        for(int i=2;i<=3;i++) {
            for(int j=2;j<=4;j++) {
                grid[i][j] = new Cell(new Brick(1));
            }
        }
    }

    public void printBoard(Ball ball) {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                if (i == ball.getRow() && j == ball.getCol()) {
                    System.out.print("o ");
                }
                else if (grid[i][j].getType() == CellType.WALL) {
                    System.out.print("w ");
                }
                else if (grid[i][j].getType() == CellType.GROUND) {
                    System.out.print("g ");
                }
                else if (grid[i][j].getType() == CellType.BRICK) {
                    System.out.print(grid[i][j].getBrick().getStrength() + " ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println("Ball Lives: " + ball.getLives());
    }

    public void moveBall(Ball ball, Direction direction) {

        int dr = -1;
        int dc = 0;

        if(direction == Direction.LT) dc = -1;
        if(direction == Direction.RT) dc = 1;

        int r = ball.getRow();
        int c = ball.getCol();

        while(true) {

            int nr = r + dr;
            int nc = c + dc;

            if(grid[nr][nc].getType() == CellType.WALL) {
                if(dc != 0) dc = -dc;
                else break;
            }
            else if(grid[nr][nc].getType() == CellType.BRICK) {

                boolean destroyed = grid[nr][nc].getBrick().hit();

                if(destroyed) {
                    grid[nr][nc] = new Cell(CellType.EMPTY);
                }

                ball.decreaseLife();
                ball.setPosition(nr, nc);
                break;
            }
            else {
                r = nr;
                c = nc;
            }
        }
    }
}
