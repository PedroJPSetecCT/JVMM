package util;

public class ConsoleUtil {
    public static void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            // Ignora interrupção
        }
    }
    
    public static void imprimirDevagar(String texto) {
        imprimirDevagar(texto, 50); // 50ms entre cada caractere
    }
    
    public static void imprimirDevagar(String texto, long delayMilissegundos) {
        for (char c : texto.toCharArray()) {
            System.out.print(c);
            pausar(delayMilissegundos);
        }
        System.out.println(); // Nova linha no final
    }
    
    public static void limparConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}