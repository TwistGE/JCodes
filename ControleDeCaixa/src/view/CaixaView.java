package view;

import model.Caixa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.time.LocalDate;

public class CaixaView extends JFrame implements ActionListener, KeyListener {
    private JLabel labelValor, labelSaldo;
    private JTextField textValor, textSaldo;
    private JButton buttonEntrada, buttonRetirada, buttonConsulta, buttonSair;
    private JTextArea textMensagem;

    private Dimension dLabel, dButton, dTextField, dTextArea, dFrame;

    private Caixa caixa;

    @Override
    public void keyPressed(KeyEvent e) {
        // vazio
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // vazio
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();

        boolean isDigit = Character.isDigit(c);
        boolean isPonto = (c == '.' || c == ',');

        if (!isDigit && !isPonto) {
            e.consume();
        }
    }

    public CaixaView() {
        //0. Definir os tamanhos padrão
        dFrame = new Dimension(350, 400);
        dLabel = new Dimension(40, 20);
        dTextField = new Dimension(150, 20);
        dButton = new Dimension(95, 20);
        dTextArea = new Dimension(295, 120);

        //1. Aparencia Janela
        this.setTitle("Controle de Caixa");
        this.setSize(dFrame);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        //2. Definir cada componente que vai na janela
        labelValor = new JLabel("Valor: ");
        labelValor.setSize(dLabel);
        labelValor.setLocation(25, 50);
        this.add(labelValor);

        labelSaldo = new JLabel("Saldo: ");
        labelSaldo.setSize(dLabel);
        labelSaldo.setLocation(25, 80);
        this.add(labelSaldo);

        textValor = new JTextField("");
        textValor.setSize(dTextField);
        textValor.setLocation(75, 50);
        this.add(textValor);

        textSaldo = new JTextField("");
        textSaldo.setSize(dTextField);
        textSaldo.setLocation(75, 80);
        this.add(textSaldo);

        buttonEntrada = new JButton("Entrada");
        buttonEntrada.setSize(dButton);
        buttonEntrada.setLocation(25, 150);
        this.add(buttonEntrada);

        buttonRetirada = new JButton("Retirada");
        buttonRetirada.setSize(dButton);
        buttonRetirada.setLocation(225, 150);
        this.add(buttonRetirada);

        buttonConsulta = new JButton("Consulta");
        buttonConsulta.setSize(dButton);
        buttonConsulta.setLocation(25, 185);
        this.add(buttonConsulta);

        buttonSair = new JButton("Sair");
        buttonSair.setSize(dButton);
        buttonSair.setLocation(225, 185);
        this.add(buttonSair);

        textMensagem = new JTextArea("");
        textMensagem.setSize(dTextArea);
        textMensagem.setLocation(25, 220);
        textMensagem.setBorder(BorderFactory.createLineBorder(Color.black));
        this.add(textMensagem);

        //3. Adicionando Listeners
        buttonSair.addActionListener(this);
        buttonConsulta.addActionListener(this);
        buttonRetirada.addActionListener(this);
        buttonEntrada.addActionListener(this);
        textValor.addKeyListener(this); // 👈 aqui, no construtor!

        //4. Criar o objeto Caixa
        caixa = new Caixa();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buttonSair) {
            JOptionPane.showMessageDialog(
                    null,
                    "Saindo com cuidado!",
                    "Sair",
                    JOptionPane.INFORMATION_MESSAGE
            );
            System.exit(0);
        }
        if (e.getSource() == buttonConsulta) {
            double saldo = caixa.getSaldo();
            textSaldo.setText(Double.toString(saldo));
        }
        if (e.getSource() == buttonEntrada) {
            try {
                double valor = Double.parseDouble(textValor.getText());
                caixa.depositar(valor);
                LocalDate data = LocalDate.now();
                String mensagem = "Deposito de R$" + valor + " efetuado em " + data + "\n";
                textMensagem.append(mensagem);
                textValor.setText("");
                textValor.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage(),
                        "Erro ao Depositar",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
        if (e.getSource() == buttonRetirada) {
            try {
                double valor = Double.parseDouble(textValor.getText());
                caixa.sacar(valor);
                LocalDate data = LocalDate.now();
                String mensagem = "Saque de R$" + valor + " efetuado em " + data + "\n";
                textMensagem.append(mensagem);
                textValor.setText("");
                textValor.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage(),
                        "Erro ao Sacar",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}