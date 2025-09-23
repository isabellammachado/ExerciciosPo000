package dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Conta;
import persistence.ConnectionFactory;

public class ContaDao {

    public void inserirConta(Conta conta) {
        String sql = "INSERT INTO aula9banco.conta (titular, saldo) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, conta.getTitular());
            stmt.setDouble(2, conta.getSaldo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saqueDeposito(int numeroConta, double valor) {
        String sql = "UPDATE aula9banco.conta SET saldo = saldo + ? WHERE numero_conta = ?";

        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, valor);  
            stmt.setInt(2, numeroConta);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void apagarConta(int numeroConta) {
        String sql = "DELETE FROM aula9banco.conta WHERE numero_conta = ?";

        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, numeroConta);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Conta> listarConta() {
        List<Conta> contas = new ArrayList<>();
        String sql = "SELECT * FROM aula9banco.conta";

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Conta conta = new Conta(
                    rs.getInt("numero_conta"),
                    rs.getString("titular"),
                    rs.getDouble("saldo")
                );
                contas.add(conta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contas;
    }

    public Conta buscarConta(int numeroConta) {
        String sql = "SELECT * FROM aula9banco.conta WHERE numero_conta = ?";

        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, numeroConta);
            ResultSet rs = stmt.executeQuery(); //faz com que numero da conta seja o id

            if (rs.next()) {
                return new Conta(
                    rs.getInt("numero_conta"),
                    rs.getString("titular"),
                    rs.getDouble("saldo")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}