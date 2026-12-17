package com.example.learning_shivam.multithreading.hacker_police;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HackerPoliceExample {

    public static void main(String[] args) {
        Random random = new Random();
        Vault vault = new Vault(random.nextInt(9999));

        List<Thread> threads = new ArrayList<>();
        threads.add(new AscendingHack(vault));
        threads.add(new DescendingHack(vault));
        threads.add(new PolicThread());

        for (Thread thread : threads) {
            thread.start();
        }

    }
}

class Vault {
    private int password;

    public Vault(int password) {
        this.password = password;
    }

    public boolean isCorrectPassword(int guess) {
        try {
            Thread.sleep(2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return this.password == guess;
    }
}

abstract class Hacker extends Thread {

    protected Vault vault;

    public Hacker(Vault vault) {
        this.vault = vault;
    }

    @Override
    public void start() {
        System.out.println("Starting Thread " + this.getName());
        super.start();
    }
}

class AscendingHack extends Hacker {
    public AscendingHack(Vault vault) {
        super(vault);
    }

    @Override
    public void run() {
        for (int guess = 0; guess < 9999; guess++) {
            if (vault.isCorrectPassword(guess)) {
                System.out.println(this.getName() + "guessed the pwd " + guess);
                System.exit(0);
            }
        }
    }
}

class DescendingHack extends Hacker {
    public DescendingHack(Vault vault) {
        super(vault);
    }

    @Override
    public void run() {
        for (int guess=9999; guess>0; guess--) {
            if (vault.isCorrectPassword(guess)) {
                System.out.println(this.getName() + "guessed the pwd " + guess);
                System.exit(0);
            }
        }
    }
}

class PolicThread extends Thread {
    @Override
    public void run() {
        for (int i=10; i>0; i--) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("The minimum time left is " + i);
        }
        System.out.println("Game Over, you are not under arrest." );
        System.exit(0);

    }
}