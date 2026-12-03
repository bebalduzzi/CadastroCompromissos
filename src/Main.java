import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Main extends JFrame {
    private final ArrayList<Contato> contatos = new ArrayList<>();
    private final ArrayList<Local> locais = new ArrayList<>();
    private final ArrayList<Compromisso> compromissos = new ArrayList<>();

    private final DefaultComboBoxModel<Contato> contatosCombo = new DefaultComboBoxModel<>();
    private final DefaultComboBoxModel<Local> locaisCombo = new DefaultComboBoxModel<>();
    private final DefaultTableModel contatosTabela = new DefaultTableModel(
            new String[]{"Nome", "Telefone"}, 0);
    private final DefaultTableModel locaisTabela = new DefaultTableModel(
            new String[]{"Local", "Endereço"}, 0);
    private final DefaultTableModel compromissosTabela = new DefaultTableModel(
            new String[]{"Contato", "Local", "Data", "Hora", "Observação"}, 0);

    private final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

    public Main() {
        setTitle("Cadastro de Compromissos");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Contatos", criarAbaContatos());
        abas.addTab("Locais", criarAbaLocais());
        abas.addTab("Compromissos", criarAbaCompromissos());
        add(abas);
    }

    private JPanel criarAbaContatos() {
        JPanel painel = painelBase();
        JTextField nome = new JTextField(20);
        JTextField telefone = new JTextField(15);
        JButton salvar = new JButton("Cadastrar contato");

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Novo contato"));
        formulario.add(new JLabel("Nome:"));
        formulario.add(nome);
        formulario.add(new JLabel("Telefone:"));
        formulario.add(telefone);
        formulario.add(new JLabel(""));
        formulario.add(salvar);

        JTable tabela = new JTable(contatosTabela);
        salvar.addActionListener(e -> {
            String nomeTexto = nome.getText().trim();
            String telefoneTexto = telefone.getText().trim();

            if (nomeTexto.isEmpty()) {
                mensagem("Informe o nome do contato.");
                return;
            }

            Contato contato = new Contato(nomeTexto, telefoneTexto);
            contatos.add(contato);
            contatosTabela.addRow(new Object[]{contato.getNome(), contato.getTelefone()});
            contatosCombo.addElement(contato);
            nome.setText("");
            telefone.setText("");
            mensagem("Contato cadastrado com sucesso!");
        });

        painel.add(formulario, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaLocais() {
        JPanel painel = painelBase();
        JTextField nome = new JTextField(20);
        JTextField endereco = new JTextField(20);
        JButton salvar = new JButton("Cadastrar local");

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Novo local"));
        formulario.add(new JLabel("Nome do local:"));
        formulario.add(nome);
        formulario.add(new JLabel("Endereço:"));
        formulario.add(endereco);
        formulario.add(new JLabel(""));
        formulario.add(salvar);

        JTable tabela = new JTable(locaisTabela);
        salvar.addActionListener(e -> {
            String nomeTexto = nome.getText().trim();
            String enderecoTexto = endereco.getText().trim();

            if (nomeTexto.isEmpty()) {
                mensagem("Informe o nome do local.");
                return;
            }

            Local local = new Local(nomeTexto, enderecoTexto);
            locais.add(local);
            locaisTabela.addRow(new Object[]{local.getNome(), local.getEndereco()});
            locaisCombo.addElement(local);
            nome.setText("");
            endereco.setText("");
            mensagem("Local cadastrado com sucesso!");
        });

        painel.add(formulario, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaCompromissos() {
        JPanel painel = painelBase();

        JComboBox<Contato> contato = new JComboBox<>(contatosCombo);
        JComboBox<Local> local = new JComboBox<>(locaisCombo);
        JTextField data = new JTextField(10);
        JTextField hora = new JTextField(8);
        JTextArea observacao = new JTextArea(3, 25);
        observacao.setLineWrap(true);
        observacao.setWrapStyleWord(true);
        JButton salvar = new JButton("Salvar compromisso");

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Novo compromisso"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        adicionarCampo(formulario, c, 0, "Contato:", contato);
        adicionarCampo(formulario, c, 1, "Local:", local);
        adicionarCampo(formulario, c, 2, "Data (dd/MM/aaaa):", data);
        adicionarCampo(formulario, c, 3, "Hora (HH:mm):", hora);
        adicionarCampo(formulario, c, 4, "Observação:", new JScrollPane(observacao));

        c.gridx = 1;
        c.gridy = 5;
        formulario.add(salvar, c);

        JTable tabela = new JTable(compromissosTabela);
        salvar.addActionListener(e -> {
            if (contato.getSelectedItem() == null || local.getSelectedItem() == null) {
                mensagem("Cadastre pelo menos um contato e um local antes do compromisso.");
                return;
            }

            try {
                LocalDate dataInformada = LocalDate.parse(data.getText().trim(), formatoData);
                LocalTime horaInformada = LocalTime.parse(hora.getText().trim(), formatoHora);
                String obs = observacao.getText().trim();

                if (obs.isEmpty()) {
                    mensagem("Informe uma observação para o compromisso.");
                    return;
                }

                Contato contatoSelecionado = (Contato) contato.getSelectedItem();
                Local localSelecionado = (Local) local.getSelectedItem();

                Compromisso compromisso = new Compromisso(
                        contatoSelecionado, localSelecionado,
                        dataInformada, horaInformada, obs);
                compromissos.add(compromisso);

                compromissosTabela.addRow(new Object[]{
                        contatoSelecionado.getNome(),
                        localSelecionado.getNome(),
                        dataInformada.format(formatoData),
                        horaInformada.format(formatoHora),
                        obs
                });

                data.setText("");
                hora.setText("");
                observacao.setText("");
                mensagem("Compromisso cadastrado com sucesso!");
            } catch (DateTimeParseException ex) {
                mensagem("Data ou hora inválida. Use dd/MM/aaaa e HH:mm. Ex.: 15/12/2026 e 19:30.");
            }
        });

        painel.add(formulario, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints c, int linha,
                                String rotulo, Component campo) {
        c.gridy = linha;
        c.gridx = 0;
        c.weightx = 0;
        painel.add(new JLabel(rotulo), c);
        c.gridx = 1;
        c.weightx = 1;
        painel.add(campo, c);
    }

    private JPanel painelBase() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        return painel;
    }

    private void mensagem(String texto) {
        JOptionPane.showMessageDialog(this, texto);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
