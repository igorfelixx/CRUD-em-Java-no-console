public class Aluno {
    private int id;
    private String nome;
    private String email;
    private int idade;

    public Aluno(){};

    public Aluno(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Aluno(int id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    //Getters e Setters
    public int getId() {return id;}
    public String getNome() {return nome;}
    public String getEmail() {return email;}
    public int getIdade() {return idade;}

    public int setId(int id) { return this.id = id; }
    public String setNome(String nome) { return this.nome = nome; }
    public String setEmail(String email) { return this.email = email; }
    public int setIdade(int idade) { return this.idade = idade; }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + email + " | " + idade;
    }
}
