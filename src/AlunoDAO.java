import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {
    public void inserirAluno(Aluno aluno){
        String sql = "INSERT INTO aluno (nome, email, idade) VALUES (?, ?, ?)";
        try {
            Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setInt(3, aluno.getIdade());

            stmt.executeUpdate();
            System.out.println("Aluno inserido com sucesso");

        } catch (SQLException e) {
            System.out.println("Deu erro ao inserir aluno: " + e);
        }

    };

    public List<Aluno> listarAlunos(){
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno";

        try {
            Connection cnn = Conexao.getConnection();
            Statement stmt = cnn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()){
                Aluno a = new Aluno(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getInt("idade")
                );
                alunos.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos: " + e);
        }
        return alunos;
    };

    public void atualizarAluno(Aluno aluno){
        String sql = "UPDATE aluno SET nome = ?, email = ?, idade = ? WHERE id = ?";
        try{
            Connection cnn = Conexao.getConnection();
            PreparedStatement stmt = cnn.prepareStatement(sql);

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setInt(3, aluno.getIdade());
            stmt.setInt(4, aluno.getId());

            stmt.executeUpdate();
            System.out.println("Aluno atualizado com sucesso !");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno: " + e);
        }
    };

    public void deletarAluno(int id){
        String sql = "DELETE from aluno WHERE id = ?";
        try {
            Connection cnn = Conexao.getConnection();
            PreparedStatement stmt = cnn.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();
            System.out.println("Aluno excluido com sucesso");

        } catch (SQLException e) {
            System.out.println("Erro ao deletar aluno "+ e);
        }
    };
}
