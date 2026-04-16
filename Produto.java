package trabalhoJava;

// Classe abstrata: serve como base para outros produtos (Pipoca, Bebida, Combo)
// A gente não cria Produto diretamente, só usa como modelo
public abstract class Produto implements Exibivel {

    private String nome;
    private String tamanho;
    private double preco;

    // Construtor: inicializa os atributos do produto
    public Produto(String nome, String tamanho, double preco) {
        setNome(nome);
        setTamanho(tamanho);
        setPreco(preco);
    }

    // Getters e Setters
    
    // nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // tamanho
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    // preço
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    // Método abstrato: cada produto deve implementar do seu jeito
    // Ex: Pipoca mostra sabor, Bebida mostra tipo, etc.
    public abstract void exibirDetalhes();
}