package trabalhoJava;

import java.util.ArrayList;

public class Lanchonete {

	private ArrayList<Produto> produtos;

	// Construtor: inicializa a lista de produtos
	public Lanchonete() {
		produtos = new ArrayList<Produto>();
	}

	// Adiciona um produto (pipoca, bebida, combo, etc.)
	public void adicionarProduto(Produto produto) {
		produtos.add(produto);
	}

	// Exibe todos os produtos que foram adicionados
	public void exibirPedido() {

		// Se não tiver nada no pedido
		if (produtos.isEmpty()) {
			System.out.println("Nenhum item comprado.");
			return;
		}

		// Percorre todos os produtos e exibe os detalhes
		for (Produto p : produtos) {
			p.exibirDetalhes();
		}
	}

	// Calcula o valor total da lanchonete
	public double calcularTotal() {
		double total = 0;

		// Soma o preço de todos os produtos
		for (Produto p : produtos) {
			total = total + p.getPreco();
		}

		return total;
	}

	// Verifica se já tem itens no pedido
	public boolean temProdutos() {
		return produtos.size() > 0;
	}

	public ArrayList<Produto> getProdutos() {
		return produtos;
	}
}