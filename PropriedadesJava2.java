import javax.swing.*;
import java.awt.*;
//Exercicio 3
public class PropriedadesJava2 {
    public static void main(String[] args) {
        JFrame janela = new JFrame("JScroll"); // Cria o Objeto Frame
        janela.setSize(600, 500); // Coloca um tamanho
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // termina a execução ao fechar a janela
        janela.setLocationRelativeTo(null); // centraliza a janela
        janela.setLayout(new GridLayout(2, 1)); // Seta um Layout para a Janela
        //Adiciona uma Fonte ao sistema
        Font Arial = new Font("Arial", Font.PLAIN, 12);
        //Cria uma Area de texto modificavel
        JTextArea TextArea = new JTextArea("Java Swing é usado para interfaces gráficas...");
        TextArea.setSize(300, 200);
        TextArea.setRows(10);
        TextArea.setColumns(30);
        TextArea.setBackground(Color.LIGHT_GRAY);
        TextArea.setFont(Arial);
        // O ScrollPane é muito util por causa do espaço do TextArea, a cada linha de texto e coluna o espaço diminui, o ScrollPane entra em ação permitindo uma navegação simples da HUD.
        JScrollPane Scroll = new JScrollPane(TextArea);

        janela.add(Scroll);
        janela.setVisible(true);
    }
}
