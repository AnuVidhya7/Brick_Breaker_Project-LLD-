Brick Breaker Game – Low Level Design (Java)
📌 Project Overview

This project is a console-based Brick Breaker Game implemented using Object-Oriented Programming (OOP) principles in Java.

The game simulates a 7x7 grid where:

The ball moves upward based on user commands.

Bricks have strength values.

Each hit reduces brick strength.

Ball has limited lives.

Game ends when lives reach zero.

This project is designed as a Low Level Design (LLD) implementation suitable for interview and academic evaluation.

🎯 Features

7x7 Grid Board

Walls surrounding the board

Ground at bottom row

Ball with configurable lives

Bricks with strength values

Three movement directions:

ST – Straight Up

LT – Left Diagonal

RT – Right Diagonal

Wall reflection logic

Brick destruction logic

Game loop until ball lives become zero

🏗️ System Design (LLD Approach)
🔹 Main Components

Game → Controls game flow

Board → Maintains grid and movement logic

Ball → Stores ball position and lives

Brick → Stores brick strength and hit logic

Cell → Represents each board cell

Direction (Enum) → Movement directions

<img width="486" height="386" alt="image" src="https://github.com/user-attachments/assets/7fa4b557-1830-40a8-8216-f36c85c413cd" />
