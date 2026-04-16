package trabalhoJava;

// Classe Pipoca herda de Produto
// // Aqui a gente adiciona informações específicas: sabor
public class Pipoca extends Produto {

	private String sabor;

	// Construtor: chama o construtor da classe Produto (super)
	// e depois define o sabor específico da pipoca
	public Pipoca(String nome, String tamanho, double preco, String sabor) {
		super(nome, tamanho, preco);
		setSabor(sabor);
	}

	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	// Implementação do método abstrato da classe Produto
	@Override
	public void exibirDetalhes() {

		// Aqui a gente mostra todas as informações da pipoca
		// usando os getters da classe Produto + atributo próprio (sabor)
		System.out.println("\nPipoca | Tamanho: " + getTamanho() + " | Sabor: " + getSabor() + " | R$ " + String.format("%.2f", getPreco()));
	}
}