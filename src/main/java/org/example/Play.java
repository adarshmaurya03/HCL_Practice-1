package org.example;

abstract class Instrument {
    // abstract method
    abstract void play();
}

// Piano class
class Piano extends Instrument {
    @Override
    void play() {
        System.out.println("Piano is playing tan tan tan tan");
    }
}

// Flute class
class Flute extends Instrument {
    @Override
    void play() {
        System.out.println("Flute is playing toot toot toot toot");
    }
}

// Guitar class
class Guitar extends Instrument {
    @Override
    void play() {
        System.out.println("Guitar is playing tin tin tin");
    }
}

public class Play {

    public static void main(String[] args) {

        // Create array of Instrument
        Instrument[] instruments = new Instrument[10];

        // Assign different instruments
        instruments[0] = new Piano();
        instruments[1] = new Flute();
        instruments[2] = new Guitar();
        instruments[3] = new Piano();
        instruments[4] = new Flute();
        instruments[5] = new Guitar();
        instruments[6] = new Piano();
        instruments[7] = new Flute();
        instruments[8] = new Guitar();
        instruments[9] = new Piano();

        // Polymorphism + instanceof check
        for (int i = 0; i < instruments.length; i++) {
            System.out.println("Index " + i + ": ");

            instruments[i].play(); // polymorphic call

            if (instruments[i] instanceof Piano) {
                System.out.println("Object stored is Piano");
            } else if (instruments[i] instanceof Flute) {
                System.out.println("Object stored is Flute");
            } else if (instruments[i] instanceof Guitar) {
                System.out.println("Object stored is Guitar");
            }

            System.out.println("------------------------");
        }
    }
}
