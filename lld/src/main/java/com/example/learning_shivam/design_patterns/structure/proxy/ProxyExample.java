package com.example.learning_shivam.design_patterns.structure.proxy;

public class ProxyExample {

    /*
    basic definition : someone actinc on someone else's behalf

    The Proxy design pattern provides a substitute or placeholder for another object.
    It controls access to the original object,
     allowing you to add extra logic before or after a request is passed to the original object.

     public interface Image {
        void display();
    }

    public class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        // Simulates a time-consuming operation
        loadFromDisk(filename);
    }

    private void loadFromDisk(String filename) {
        System.out.println("Loading " + filename + " from disk...");
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

        public class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            // Lazy initialization: create the real object only when needed
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}

     */
}
