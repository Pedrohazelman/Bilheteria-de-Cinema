package trabalhoJava;

// Classe Bebida herda de Produto
// Aqui a gente adiciona informações específicas: tipo e sabor
public class Bebida extends Produto {

	private String tipo;
	private String sabor;

	// Construtor: chama o da classe Produto e depois define tipo e sabor
	public Bebida(String nome, String tamanho, double preco, String tipo, String sabor) {
		super(nome, tamanho, preco);
		setTipo(tipo);
		setSabor(sabor);
	}

	// Getters e Setters

	// tipo (Refrigerante, Suco, Água)
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	// sabor
	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	// Implementação do método abstrato da classe Produto
	@Override
	public void exibirDetalhes() {

		// Exibe todas as informações da bebida
		// Mistura atributos da classe Produto + atributos próprios
		System.out.println("\nBebida | Tipo: " + getTipo() + " | Sabor: " + getSabor() + " | Tamanho: " + getTamanho() + " | R$ " + String.format("%.2f", getPreco()));
	}
}