public class Categoria {
    private int id;
    private String nome;
    private Boolean ativo;

    public Categoria(String nome, Boolean ativo) {
        this.nome = nome;
        this.ativo = ativo;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public Boolean getAtivo() { return ativo; }
    public Boolean isAtivo() { return ativo; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}