package trabalhoJava;

// Classe Combo também herda de Produto
// Aqui usamos COMPOSIÇÃO: um combo é formado por uma pipoca + uma bebida
public class Combo extends Produto {

	private Pipoca pipoca;
	private Bebida bebida;

	// Construtor
	// Recebe os objetos Pipoca e Bebida já criados
	public Combo(String nome, double preco, Pipoca pipoca, Bebida bebida) {
		super(nome, "Combo", preco);
		this.pipoca = pipoca;
		this.bebida = bebida;
	}

	// Getters, não precisa setter porque o combo já é criado pronto
	public Pipoca getPipoca() {
		return pipoca;
	}

	public Bebida getBebida() {
		return bebida;
	}

	@Override
	public void exibirDetalhes() {

		// Exibe o preço do combo
		System.out.println("\nCombo | R$ " + String.format("%.2f", getPreco()));

		// Aqui mostramos os itens dentro do combo, fica melhor pra visualização do usuário.
		System.out.println("   ↳ Pipoca | Tamanho: " + pipoca.getTamanho() + " | Sabor: " + pipoca.getSabor());

		System.out.println("   ↳ Bebida | Tipo: " + bebida.getTipo() + " | Sabor: " + bebida.getSabor() + " | Tamanho: " + bebida.getTamanho());
	}
}