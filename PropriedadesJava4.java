import javax.swing.*;
import java.awt.*;

public class PropriedadesJava4 {
    public static void main(String[] args) {
        // Exercicio 6
        JFrame janela = new JFrame("JScroll"); // Cria o Objeto Frame
        janela.setSize(600, 500); // Coloca um tamanho
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // termina a execução ao fechar a janela
        janela.setLocationRelativeTo(null); // centraliza a janela
        janela.setLayout(new GridLayout()); // Seta um Layout para a Janela

        JPanel Esquerdo = new JPanel();
        JPanel Direito = new JPanel();
        JSplitPane Dividido = new JSplitPane(JSplitPane.VERTICAL_SPLIT, Esquerdo, Direito);
        //Define o Ponto Inicial da Divisoria do JSplaitPane.
        Dividido.setDividerLocation(250);
        JLabel Label1 = new JLabel("Esquerda");
        JLabel Label2 = new JLabel("Direita");

        janela.add(Dividido);
        Esquerdo.add(Label1);
        Direito.add(Label2);

        janela.setVisible(true);
    }
}
