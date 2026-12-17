package com.example.learning_shivam.multithreading.ping_pong;

public class PingPondExample {

    public static void main(String[] args) {
        Game game = new Game();
        Thread t1 = new PingThread(game);
        Thread t2 = new PongThread(game);

        t1.start();
        t2.start();
    }
}

class Game {
    boolean pingTerm = true;

    public synchronized  void printPing() throws InterruptedException {
        while (!pingTerm) {
            wait();
        }
        System.out.println("Ping");
        pingTerm = false;
        notify();
    }

    public synchronized  void printPong() throws InterruptedException {
        while (pingTerm) {
            wait();
        }
        System.out.println("Pong");
        pingTerm = true;
        notify();
    }
}

class PingThread extends Thread {
    private Game game;
    PingThread (Game game) {
        this.game = game;
    }
    @Override
    public void run() {
        for (int i = 0; i < 25; i++) {
            try {
                game.printPing();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class PongThread extends Thread {
    private Game game;
    PongThread (Game game) {
        this.game = game;
    }
    @Override
    public void run() {
        for (int i = 0; i < 25; i++) {
            try {
                game.printPong();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
