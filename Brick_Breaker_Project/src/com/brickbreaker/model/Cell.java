package com.brickbreaker.model;

public class Cell {
	private CellType type;
    private Brick brick;

    public Cell(CellType type) {
        this.type = type;
    }

    public Cell(Brick brick) {
        this.type = CellType.BRICK;
        this.brick = brick;
    }

    public CellType getType() {
        return type;
    }

    public Brick getBrick() {
        return brick;
    }

    public void setType(CellType type) {
        this.type = type;
    }
}
