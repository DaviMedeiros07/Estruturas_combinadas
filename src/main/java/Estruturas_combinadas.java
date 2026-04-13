import javax.swing.JOptionPane;

public class Estruturas_combinadas {

    public static void main(String[] args) {
        int soma = 0;

        int n = Integer.parseInt(
            JOptionPane.showInputDialog("Digite um numero positivo ou -1 para sair")
        );

        while (n > 0) {
            soma = soma + n;

            n = Integer.parseInt(
                JOptionPane.showInputDialog("Digite um numero positivo ou -1 para sair")
            );
        }

        System.out.println("A soma é " + soma);
    }
}