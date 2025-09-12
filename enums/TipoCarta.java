package enums;

public enum TipoCarta {
    ALIMENTO(2),      // Carta de alimento - aumenta energia
    AMEACA(-2),       // Carta de ameaça - diminui energia
    EVENTO_BOM(1),    // Evento positivo - pequeno bônus
    EVENTO_RUIM(-1);  // Evento negativo - pequena penalidade
    
    private final int modificadorEnergia;
    
    TipoCarta(int modificadorEnergia) {
        this.modificadorEnergia = modificadorEnergia;
    }
    
    public int getModificadorEnergia() {
        return modificadorEnergia;
    }
}