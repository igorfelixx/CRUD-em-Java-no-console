import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        AlunoDAO dao = new AlunoDAO();

        while (true) {
            System.out.println("\n=== CRUD de Alunos ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    dao.inserirAluno(new Aluno(nome, email, idade));
                    break;
                case 2:
                    List<Aluno> alunos = dao.listarAlunos();
                    alunos.forEach(System.out::println);
                case 3:
                    System.out.print("ID do aluno para atualizar: ");
                    int id = sc.nextInt();
                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();
                    System.out.print("Novo email: ");
                    String novoEmail = sc.nextLine();
                    System.out.print("Nova idade: ");
                    int novaIdade = sc.nextInt();
                    dao.atualizarAluno(new Aluno(id, novoNome, novoEmail, novaIdade));
                    break;
                case 4:
                    System.out.print("ID do aluno para deletar: ");
                    int idDelete = sc.nextInt();
                    dao.deletarAluno(idDelete);
                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
