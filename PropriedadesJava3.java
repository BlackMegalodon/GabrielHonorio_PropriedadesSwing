import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;
import java.awt.*;
//Exercicio 4
public class PropriedadesJava3 {
    public static void main(String[] args) throws ParseException {
        JFrame janela = new JFrame("JScroll"); // Cria o Objeto Frame
        janela.setSize(600, 500); // Coloca um tamanho
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // termina a execução ao fechar a janela
        janela.setLocationRelativeTo(null); // centraliza a janela
        janela.setLayout(new GridLayout()); // Seta um Layout para a Janela
        // O MaskFormatter adiciona uma espécie de molde para o TextField reduzindo as Modificações que podem
        //ser feitas para uma coleta e visualização melhor de informação mas isso só aplicavel no FormattedTextField.
        MaskFormatter Mask = new MaskFormatter("##/##/####");
        Mask.setPlaceholderCharacter('_');

        JFormattedTextField TextFieldForm = new JFormattedTextField(Mask);

        JLabel Label = new JLabel("Data de Nascimento");

        janela.add(Label);
        janela.add(TextFieldForm);
        janela.setVisible(true);
    }
}
