import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Pacientes extends JFrame {
    private JTextField txtNome, txtIdade, txtPeso, txtAltura;
    private JButton btnIncluir, btnLimpar, btnApresentar, btnPesquisar, btnCreditos, btnSair;

    public Pacientes() {
        super("Cadastro de Pacientes");
        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("Nome:")); txtNome = new JTextField(); add(txtNome);
        add(new JLabel("Idade:")); txtIdade = new JTextField(); add(txtIdade);
        add(new JLabel("Peso:")); txtPeso = new JTextField(); add(txtPeso);
        add(new JLabel("Altura:")); txtAltura = new JTextField(); add(txtAltura);

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentar = new JButton("Apresenta Dados");
        btnPesquisar = new JButton("Pesquisar");
        btnCreditos = new JButton("Créditos");
        btnSair = new JButton("Sair");

        add(btnIncluir); add(btnLimpar);
        add(btnApresentar); add(btnPesquisar);
        add(btnCreditos); add(btnSair);

        btnIncluir.addActionListener(e -> incluirPaciente());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentar.addActionListener(e -> apresentarDados());
        btnPesquisar.addActionListener(e -> pesquisarPaciente());
        btnCreditos.addActionListener(e -> mostrarCreditos());
        btnSair.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
    }

    private void incluirPaciente() {
        try (Connection conn = Conexao.getConnection()) {
            String nome = txtNome.getText();
            int idade = Integer.parseInt(txtIdade.getText());
            float peso = Float.parseFloat(txtPeso.getText());
            float altura = Float.parseFloat(txtAltura.getText());

            String sql = "INSERT INTO pacientes (nome, idade, peso, altura) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nome); ps.setInt(2, idade);
            ps.setFloat(3, peso); ps.setFloat(4, altura);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Paciente incluído com sucesso!");
            limparCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: verifique os tipos de dados.");
        } catch (SQLException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao inserir no banco: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        txtNome.setText(""); txtIdade.setText("");
        txtPeso.setText(""); txtAltura.setText("");
    }

    private void apresentarDados() {
        try (Connection conn = Conexao.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM pacientes");
            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                  .append(", Nome: ").append(rs.getString("nome"))
                  .append(", Idade: ").append(rs.getInt("idade"))
                  .append(", Peso: ").append(rs.getFloat("peso"))
                  .append(", Altura: ").append(rs.getFloat("altura"))
                  .append("\n");
            }
            JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "Nenhum paciente encontrado.");
        } catch (SQLException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar dados: " + ex.getMessage());
        }
    }

    private void pesquisarPaciente() {
        String nome = JOptionPane.showInputDialog(this, "Digite o nome para pesquisar:");
        if (nome != null && !nome.isEmpty()) {
            try (Connection conn = Conexao.getConnection()) {
                String sql = "SELECT * FROM pacientes WHERE nome LIKE ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, "%" + nome + "%");
                ResultSet rs = ps.executeQuery();

                StringBuilder sb = new StringBuilder();
                while (rs.next()) {
                    sb.append("ID: ").append(rs.getInt("id"))
                      .append(", Nome: ").append(rs.getString("nome"))
                      .append(", Idade: ").append(rs.getInt("idade"))
                      .append(", Peso: ").append(rs.getFloat("peso"))
                      .append(", Altura: ").append(rs.getFloat("altura"))
                      .append("\n");
                }
                JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "Paciente não encontrado.");
            } catch (SQLException | ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao pesquisar: " + ex.getMessage());
            }
        }
    }

    private void mostrarCreditos() {
        JOptionPane.showMessageDialog(this, "Desenvolvido por:\nAluno 1\nAluno 2");
    }

    public static void main(String[] args) {
        new Pacientes();
    }
}
