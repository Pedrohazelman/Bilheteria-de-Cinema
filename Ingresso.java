package trabalhoJava;

public class Ingresso {

	private String nomeFilme;
	private String tipoSala;
	private String assento;
	private double preco;

	// Construtor
	// Define o ingresso e já calcula o preço com base no tipo da sala
	public Ingresso(String nomeFilme, String tipoSala, String assento) {
		this.nomeFilme = nomeFilme;
		this.tipoSala = tipoSala;
		this.assento = assento;

		// Aqui definimos o preço com base no tipo da sala
		// Cada tipo tem um valor diferente
		switch (tipoSala) {
		case "2D":
			this.preco = 25.00;
			break;
		case "3D":
			this.preco = 35.00;
			break;
		case "VIP":
			this.preco = 50.00;
			break;
		default:
			// Caso venha um tipo inesperado, o preço padrão é definido como 25.00
			this.preco = 25.00;
		}
	}

	// Getters
	public String getNomeFilme() {
		return nomeFilme;
	}

	public String getTipoSala() {
		return tipoSala;
	}

	public String getAssento() {
		return assento;
	}

	public double getPreco() {
		return preco;
	}

	// Aqui mostramos todas as informações do ingresso
	public void exibirDetalhes() {
		
		System.out.println("🎟 Ingresso | Filme: " + nomeFilme + " | Tipo: " + tipoSala + " | Assento: " + assento + " | R$ " + String.format("%.2f", preco));
	}
}