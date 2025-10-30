import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Janela Principal da Aplicação de Calculadora.
 * Gerencia a Interface Gráfica (GUI) e a manipulação de eventos do usuário.
 * Atua como o controlador, utilizando a classe 'Calculadora' para as operações matemáticas.
 */
public class CalculadoraGUI extends JFrame implements ActionListener {

    // --- Componentes da Interface ---
    private final JTextField displayCampo; // Campo de texto para exibir a entrada/saída
    private final Calculadora motorCalculo; // Instância da lógica de negócio

    // --- Constantes para Comandos Específicos ---
    private static final String COMANDO_RESET = "C";
    private static final String COMANDO_IGUAL = "=";
    private static final String COMANDO_APAGAR = "DEL"; // Novo comando para Backspace
    private static final String COMANDO_PORCENTAGEM = "%";
    private static final String COMANDO_SINAL = "±";
    private static final String SEPARADOR_DECIMAL = ".";

    // --- Estado Interno da Calculadora ---
    private String operacaoPendente = ""; // Armazena a operação (+, -, *, /) selecionada
    private double valorAcumulado = 0.0;  // O primeiro operando ou resultado parcial
    private boolean aguardandoNovoNumero = true;

    /**
     * Construtor: Inicializa o frame da calculadora e seus componentes.
     */
    public CalculadoraGUI() {
        // Inicializa o motor de cálculo
        motorCalculo = new Calculadora();

        // --- Configuração Básica da Janela ---
        setTitle("Calculadora");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // --- Configuração do Display (Onde os números aparecem) ---
        displayCampo = new JTextField("0");
        configurarDisplay();

        // --- Layout Principal (Container para o display e os botões) ---
        JPanel painelPrincipal = criarPainelPrincipal();
        painelPrincipal.add(displayCampo, BorderLayout.NORTH);

        // --- Criação e Organização dos Botões ---
        JPanel painelTeclado = criarPainelTeclado();
        painelPrincipal.add(painelTeclado, BorderLayout.CENTER);

        // Finalização do Frame
        add(painelPrincipal);
        pack(); // Ajusta o tamanho
        setLocationRelativeTo(null); // Centraliza na tela
    }

    /**
     * Define o estilo e comportamento do campo de exibição.
     */
    private void configurarDisplay() {
        displayCampo.setEditable(false);
        displayCampo.setHorizontalAlignment(JTextField.RIGHT);
        displayCampo.setFont(new Font("Monospaced", Font.BOLD, 28));
    }

    /**
     * Cria o painel principal com margens e layout.
     * @return O painel principal configurado.
     */
    private JPanel criarPainelPrincipal() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        return painel;
    }

    /**
     * Cria e preenche o painel que contém todos os botões da calculadora.
     * @return O painel de botões configurado.
     */
    private JPanel criarPainelTeclado() {
        JPanel painelBotoes = new JPanel(new GridLayout(5, 4, 8, 8));

        // Layout de 20 botões (5 linhas, 4 colunas)
        String[] layoutNovo = {
                COMANDO_RESET, COMANDO_SINAL, COMANDO_PORCENTAGEM, "/", // C, +/-, %, /
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                COMANDO_APAGAR, "0", SEPARADOR_DECIMAL, COMANDO_IGUAL // DEL, 0, ., =
        };

        for (String texto : layoutNovo) {
            JButton botao = criarBotao(texto);
            if (texto.matches("[0-9]")) {
                botao.setBackground(new Color(240, 240, 240));
            } else if (texto.matches("[+-/*]")) {
                botao.setBackground(new Color(255, 160, 0)); // Laranja para operações
                botao.setForeground(Color.WHITE);
            } else if (texto.equals(COMANDO_IGUAL)) {
                botao.setBackground(new Color(50, 205, 50)); // Verde para o Igual
                botao.setForeground(Color.WHITE);
            } else {
                botao.setBackground(new Color(210, 210, 210));
            }
            painelBotoes.add(botao);
        }
        return painelBotoes;
    }

    /**
     * Cria e configura um botão padrão para a calculadora.
     * @param texto O rótulo do botão.
     * @return O objeto JButton configurado.
     */
    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.addActionListener(this);
        botao.setFont(new Font("SansSerif", Font.PLAIN, 20));
        return botao;
    }

    /**
     * Trata todos os eventos de clique nos botões da calculadora.
     * @param e O evento de ação disparado.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("[0-9]")) {
            processarDigito(comando);
        } else if (comando.equals(SEPARADOR_DECIMAL)) {
            processarPontoDecimal();
        } else if (comando.equals(COMANDO_RESET)) {
            resetarEstado();
        } else if (comando.equals(COMANDO_APAGAR)) { // Implementação do novo DEL
            apagarUltimoDigito();
        } else if (comando.equals(COMANDO_SINAL)) { // Implementação do novo ±
            inverterSinal();
        } else if (comando.equals(COMANDO_PORCENTAGEM)) { // Implementação do novo %
            calcularPorcentagem();
        } else if (comando.matches("[+\\-*/]")) {
            processarOperacaoBinaria(comando);
        } else if (comando.equals(COMANDO_IGUAL)) {
            processarResultado();
        }
    }

    // --- Métodos de Processamento de Eventos

    private void processarDigito(String digito) {
        if (aguardandoNovoNumero || displayCampo.getText().equals("0")) {
            displayCampo.setText(digito);
            aguardandoNovoNumero = false;
        } else {
            displayCampo.setText(displayCampo.getText() + digito);
        }
    }

    private void processarPontoDecimal() {
        if (aguardandoNovoNumero) {
            displayCampo.setText("0" + SEPARADOR_DECIMAL);
            aguardandoNovoNumero = false;
        } else if (!displayCampo.getText().contains(SEPARADOR_DECIMAL)) {
            displayCampo.setText(displayCampo.getText() + SEPARADOR_DECIMAL);
        }
    }

    private void resetarEstado() {
        displayCampo.setText("0");
        operacaoPendente = "";
        valorAcumulado = 0.0;
        aguardandoNovoNumero = true;
    }

    /**
     * Apaga o último dígito do display.
     */
    private void apagarUltimoDigito() {
        if (aguardandoNovoNumero) return; // Não apaga se estiver esperando um novo número

        String textoAtual = displayCampo.getText();
        if (textoAtual.length() > 1) {
            // Remove o último caractere
            displayCampo.setText(textoAtual.substring(0, textoAtual.length() - 1));
        } else {
            // Se restar apenas um dígito ou um sinal, reseta para "0"
            displayCampo.setText("0");
            aguardandoNovoNumero = true;
        }
    }

    /**
     * Inverte o sinal do número no display.
     */
    private void inverterSinal() {
        try {
            double valor = Double.parseDouble(displayCampo.getText());
            valor *= -1;
            displayCampo.setText(String.valueOf(valor));
        } catch (NumberFormatException e) {
            // Ignora se o display não for um número (ex: "ERRO!")
        }
    }

    /**
     *Calcula o valor da porcentagem do número exibido.
     */
    private void calcularPorcentagem() {
        try {
            double valor = Double.parseDouble(displayCampo.getText());
            double resultado = motorCalculo.calcularPorcentagem(valor);
            displayCampo.setText(String.valueOf(resultado));
            // O estado de 'aguardandoNovoNumero' deve ser true após a operação unária
            aguardandoNovoNumero = true;
        } catch (NumberFormatException e) {
            exibirErro("Entrada Inválida", "O valor não é válido para cálculo de porcentagem.");
        }
    }

    private void processarOperacaoBinaria(String novaOperacao) {
        if (!operacaoPendente.isEmpty()) {
            executarCalculo(displayCampo.getText());
        }
        try {
            valorAcumulado = Double.parseDouble(displayCampo.getText());
        } catch (NumberFormatException e) {
            valorAcumulado = 0.0;
        }
        operacaoPendente = novaOperacao;
        aguardandoNovoNumero = true;
    }

    private void processarResultado() {
        if (!operacaoPendente.isEmpty()) {
            executarCalculo(displayCampo.getText());
            operacaoPendente = "";
        }
    }

    /**
     * Executa a operação matemática com o valor acumulado e o novo valor no display.
     * @param segundoValorStr O segundo operando como String.
     */
    private void executarCalculo(String segundoValorStr) {
        try {
            double segundoValor = Double.parseDouble(segundoValorStr);
            double resultado = 0.0;

            switch (operacaoPendente) {
                case "+":
                    resultado = motorCalculo.somar(valorAcumulado, segundoValor);
                    break;
                case "-":
                    resultado = motorCalculo.subtrair(valorAcumulado, segundoValor);
                    break;
                case "*":
                    resultado = motorCalculo.multiplicar(valorAcumulado, segundoValor);
                    break;
                case "/":
                    resultado = motorCalculo.dividir(valorAcumulado, segundoValor);
                    break;
                default:
                    resultado = segundoValor;
            }

            displayCampo.setText(String.valueOf(resultado));
            valorAcumulado = resultado;
            aguardandoNovoNumero = true;

        } catch (NumberFormatException ex) {
            exibirErro("Entrada Inválida", "O valor digitado não é um número válido.");
            resetarEstado();
        } catch (ArithmeticException ex) {
            exibirErro("Erro de Cálculo", ex.getMessage());
            resetarEstado();
        }
    }

    /**
     * Exibe uma caixa de diálogo de erro e reseta o display.
     * @param titulo Título da janela de erro.
     * @param mensagem Mensagem detalhada do erro.
     */
    private void exibirErro(String titulo, String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, titulo, JOptionPane.ERROR_MESSAGE);
        displayCampo.setText("ERRO!");
        aguardandoNovoNumero = true;
    }
}