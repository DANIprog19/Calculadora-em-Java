import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        Cientifica cientifica= new Cientifica();

        JFrame frame = new JFrame("CALCULADORA JAVA");
        frame.setSize(325, 325);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel painelTelas = new JPanel();
        painelTelas.setLayout(new GridLayout(2, 1));

        JTextField Tela1 = new JTextField(25);
        JTextField Tela2 = new JTextField(25);
        painelTelas.add(Tela1, BorderLayout.NORTH);
        painelTelas.add(Tela2, BorderLayout.NORTH);

        frame.add(painelTelas, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout());

        JButton somar = new JButton("SOMA");
        JButton subtrair = new JButton("SUBTRAÇÃO");
        JButton dividir = new JButton("DIVISÃO");
        JButton multiplicar = new JButton("MULTIPLICAÇÃO");
        JButton raiz = new JButton("RAIZ");
        JButton potencia = new JButton("POTENCIA");
        JButton seno = new JButton("SENO");
        JButton cosseno = new JButton("COSSENO");

        painelBotoes.add(somar);
        painelBotoes.add(subtrair);
        painelBotoes.add(dividir);
        painelBotoes.add(multiplicar);
        painelBotoes.add(raiz);
        painelBotoes.add(potencia);
        painelBotoes.add(seno);
        painelBotoes.add(cosseno);

        frame.add(painelBotoes, BorderLayout.CENTER);

        JLabel resultadoLabel = new JLabel("RESULTADO: ");
        resultadoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(resultadoLabel, BorderLayout.SOUTH);

        somar.addActionListener(e -> {
            String texto1 = Tela1.getText();
            String texto2 = Tela2.getText();
            float a = Float.parseFloat(texto1);
            float b = Float.parseFloat(texto2);
            float resultado = a + b;

            resultadoLabel.setText("RESULTADO: " + resultado);
        });
        subtrair.addActionListener(e -> {
            String texto1 = Tela1.getText();
            String texto2 = Tela2.getText();
            float a = Float.parseFloat(texto1);
            float b = Float.parseFloat(texto2);
            float resultado = a - b;

            resultadoLabel.setText("RESULTADO: " + resultado);
        });
        dividir.addActionListener(e -> {
            String texto1 = Tela1.getText();
            String texto2 = Tela2.getText();
            float a = Float.parseFloat(texto1);
            float b = Float.parseFloat(texto2);
            float resultado = a / b;

            resultadoLabel.setText("RESULTADO: " + resultado);
        });
        multiplicar.addActionListener(e -> {
            String texto1 = Tela1.getText();
            String texto2 = Tela2.getText();
            float a = Float.parseFloat(texto1);
            float b = Float.parseFloat(texto2);
            float resultado = a * b;

            resultadoLabel.setText("RESULTADO: " + resultado);
        });

        raiz.addActionListener(e -> {
            String texto1 = Tela1.getText();
                double x = Double.parseDouble(texto1);
                resultadoLabel.setText("RESULTADO: " + cientifica.raiz(x));

        });

        potencia.addActionListener(e -> {
            String texto1 = Tela1.getText();
            String texto2 = Tela2.getText();
            double a = Double.parseDouble(texto1);
            double b = Double.parseDouble(texto2);
            resultadoLabel.setText("RESULTADO: " + cientifica.potencia(a,b));
        });

        seno.addActionListener(e -> {
            String texto1 = Tela1.getText();
            double x = Double.parseDouble(texto1);
            resultadoLabel.setText("RESULTADO: " + cientifica.seno(x));
        });

        cosseno.addActionListener(e -> {
            String texto1 = Tela1.getText();
            double x = Double.parseDouble(texto1);
            resultadoLabel.setText("RESULTADO: " + cientifica.cosseno(x));
        });
        frame.setVisible(true);
    }
}