package enums;

public enum TipoCasa {
    ALIMENTO(2, true),      // Aumenta energia em 2 e tem carta
    AMEACA(-2, true),       // Diminui energia em 2 e tem carta
    EVENTO(0, true),        // Não altera energia diretamente, mas tem carta
    VAZIA(0, false);        // Não tem efeito nem carta
    
    private final int modificadorEnergia;
    private final boolean temCarta;
    
    TipoCasa(int modificadorEnergia, boolean temCarta) {
        this.modificadorEnergia = modificadorEnergia;
        this.temCarta = temCarta;
    }
    
    public int getModificadorEnergia() {
        return modificadorEnergia;
    }
    
    public boolean temCarta() {
        return temCarta;
    }
}
