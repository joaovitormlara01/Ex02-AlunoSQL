package com.ti2cc.crud_aluno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    private Connection conexao;

    public AlunoDAO() {
        try {
            String url = "jdbc:postgresql://localhost:5432/teste";
            String usuario = "postgres";
            String senha = "joao1011";

            conexao = DriverManager.getConnection(url, usuario, senha);

            System.out.println("Conectado ao PostgreSQL");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean inserir(Aluno aluno) {

        boolean status = false;

        try {
            String sql = "INSERT INTO aluno (nome, idade) VALUES (?, ?)";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, aluno.getNome());
            st.setInt(2, aluno.getIdade());

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return status;
    }

    public List<Aluno> listar() {

        List<Aluno> alunos = new ArrayList<>();

        try {

            String sql = "SELECT * FROM aluno";

            Statement st = conexao.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Aluno a = new Aluno(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("idade")
                );

                alunos.add(a);
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return alunos;
    }

    public boolean atualizar(Aluno aluno) {

        boolean status = false;

        try {

            String sql = "UPDATE aluno SET nome=?, idade=? WHERE id=?";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setString(1, aluno.getNome());
            st.setInt(2, aluno.getIdade());
            st.setInt(3, aluno.getId());

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return status;
    }

    public boolean excluir(int id) {

        boolean status = false;

        try {

            String sql = "DELETE FROM aluno WHERE id=?";

            PreparedStatement st = conexao.prepareStatement(sql);

            st.setInt(1, id);

            st.executeUpdate();
            st.close();

            status = true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return status;
    }
}