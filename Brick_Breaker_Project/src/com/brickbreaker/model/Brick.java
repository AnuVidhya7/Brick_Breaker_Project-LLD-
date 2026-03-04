package com.brickbreaker.model;

public class Brick {
	private int strength;

    public Brick(int strength) {
        this.strength = strength;
    }

    public boolean hit() {
        strength--;
        return strength == 0;
    }

    public int getStrength() {
        return strength;
    }
}
