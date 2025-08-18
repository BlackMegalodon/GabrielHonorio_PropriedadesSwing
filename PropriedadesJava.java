import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.*;
import java.awt.*;
//exercicios 1 e 2
public class PropriedadesJava {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Propriedades"); // Cria o Objeto Frame
        janela.setSize(600, 500); // Coloca um tamanho
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // termina a execução ao fechar a janela
        janela.setLocationRelativeTo(null); // centraliza a janela
        janela.setLayout(new GridLayout()); // Seta um Layout para a Janela

        // Cria um painel em frame
        JPanel panel = new JPanel();
        panel.setSize(300, 200);
        panel.setBackground(Color.GREEN);
        // Borda para estilo
        Border border = BorderFactory.createTitledBorder("JAVA SWING");
        panel.setBorder(border);
        // JTextFIeld por que sim
        JTextField campo = new JTextField("Digite Nome");
        campo.setSize(100, 50);
        campo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                campo.setText("");
            }
        });

        // Area de Texto
        JTextArea area = new JTextArea("Digite o que necessitas");
        area.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                area.setText(""); // Limpa o campo se o texto de orientação estiver presente
            }
        });
        // Outros paneis
        JPanel panel2 = new JPanel();
        panel2.setSize(300, 200);
        JPanel panel3 = new JPanel();
        panel3.setSize(300, 200);
        panel3.setBackground(Color.BLUE);
        JPanel panel4 = new JPanel();
        panel4.setSize(300, 200);

        JButton button = new JButton("Clique aqui nunca que seria virus");
        button.setBackground(Color.YELLOW);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(janela, "Parabéns acabas de adquirir Virus Undertale Yellow Edition");
            }
        });

        JTabbedPane tabbedPane = new JTabbedPane();
        panel2.add(new JLabel("Bem vindo ao menu de Opções"));
        tabbedPane.addTab("Configurações", panel2);
        tabbedPane.addTab("Perfil", panel3);
        tabbedPane.addTab("Ajuda", panel4);

        // adiciona os componentes em frame
        panel.add(button);
        panel3.add(campo);
        panel4.add(area);
        janela.add(panel);
        janela.add(tabbedPane);

        janela.setVisible(true);
    }
}
