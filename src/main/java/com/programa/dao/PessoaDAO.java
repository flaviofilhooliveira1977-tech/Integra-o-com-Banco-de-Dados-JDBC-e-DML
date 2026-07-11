package com.programa.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.programa.database.ConnectionFactory;
import com.programa.model.Pessoa;

public class PessoaDAO {

    public void salvar(Pessoa pessoa) {

    String sql = "INSERT INTO pessoa (nome, cpf, email, telefone) VALUES (?, ?, ?, ?)";

    try (
        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setString(1, pessoa.getNome());
        stmt.setString(2, pessoa.getCpf());
        stmt.setString(3, pessoa.getEmail());
        stmt.setString(4, pessoa.getTelefone());

        stmt.executeUpdate();

        System.out.println("Pessoa salva com sucesso!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public List<Pessoa> listar() {

    List<Pessoa> pessoas = new ArrayList<>();

    String sql = "SELECT * FROM pessoa";

    try (
        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()
    ) {

        while (rs.next()) {

            Pessoa pessoa = new Pessoa();

            pessoa.setId(rs.getInt("id"));
            pessoa.setNome(rs.getString("nome"));
            pessoa.setCpf(rs.getString("cpf"));
            pessoa.setEmail(rs.getString("email"));
            pessoa.setTelefone(rs.getString("telefone"));

            pessoas.add(pessoa);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return pessoas;
}
}
