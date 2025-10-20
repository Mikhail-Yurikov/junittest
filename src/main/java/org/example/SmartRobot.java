package org.example;

public class SmartRobot extends Robot {
    private int steps;

    @Override
    public void moveRight() {
        steps++;
        super.moveRight();
    }

    @Override
    public void moveLeft() {
        steps++;
        super.moveLeft();
    }

    @Override
    public void moveUp() {
        steps++;
        super.moveUp();
    }

    @Override
    public void moveDown() {
        steps++;
        super.moveDown();
    }

    public int getStepsCount() {
        return steps; // ваш код
    }
}
