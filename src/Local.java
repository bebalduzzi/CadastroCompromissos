public class Local {
    private String nome;
    private String endereco;

    public Local(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }

    @Override
    public String toString() {
        return nome;
    }
}
