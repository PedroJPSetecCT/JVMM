package modelo;

import java.util.Random;

public class Dado {
    private final Random random;
    
    public Dado() {
        this.random = new Random();
    }
    
    public int rolar() {
        return random.nextInt(6) + 1; // Gera número entre 1 e 6
    }
}
