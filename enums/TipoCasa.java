package enums;

public enum TipoCasa {
    ALIMENTO(2),    // Aumenta energia em 2
    AMEACA(-2);     // Diminui energia em 2
    
    private final int modificadorEnergia;
    
    TipoCasa(int modificadorEnergia) {
        this.modificadorEnergia = modificadorEnergia;
    }
    
    public int getModificadorEnergia() {
        return modificadorEnergia;
    }
}
