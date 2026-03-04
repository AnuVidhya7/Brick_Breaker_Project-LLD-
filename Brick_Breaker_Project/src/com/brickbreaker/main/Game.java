package com.brickbreaker.main;
import java.util.Scanner;

import com.brickbreaker.model.*;
import com.brickbreaker.service.Board;
public class Game {
	public static void main(String[] args) {

        Board board = new Board();
        Ball ball = new Ball(6,3,5);

        Scanner sc = new Scanner(System.in);

        while(ball.getLives() > 0) {

            board.printBoard(ball);

            System.out.println("Enter Command (ST, LT, RT): ");
            String input = sc.nextLine();

            Direction direction = Direction.valueOf(input);

            board.moveBall(ball, direction);
        }

        System.out.println("Game Over!");
        sc.close();
    }
}
