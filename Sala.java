package trabalhoJava;

public class Sala {
	private int numero;
	private String tipo;
	private Filme filme;
	private MapaCinema mapa;

	public Sala(int numero, String tipo, Filme filme, int linhas, int colunas) {
		this.numero = numero;
		this.tipo = tipo;
		this.filme = filme;
		this.mapa = new MapaCinema(linhas, colunas);
	}

	// Getters e Setters
	public int getNumero() {
		return numero;
	}

	public String getTipo() {
		return tipo;
	}

	public Filme getFilme() {
		return filme;
	}

	public MapaCinema getMapa() {
		return mapa;
	}

	// Métodos

	public void mostrarMapa() {
		mapa.mostrarMapa();
	}

	public boolean assentoLivre(int linha, int coluna) {
		return mapa.isAssentoLivre(linha, coluna);
	}

	public boolean coordenadaValida(int linha, int coluna) {
		return mapa.isCoordenadasValidas(linha, coluna);
	}

	public void reservarAssento(int linha, int coluna) {
		mapa.reservarAssento(linha, coluna);
	}

	public Ingresso reservarIngresso(int linha, int coluna) {

		if (mapa.isCoordenadasValidas(linha, coluna) == false) {
			return null;
		}

		if (mapa.isAssentoLivre(linha, coluna) == false) {
			return null;
		}

		mapa.reservarAssento(linha, coluna);

		Ingresso ingresso = new Ingresso(filme.getNome(), tipo, "[" + linha + "][" + coluna + "]");

		return ingresso;
	}

	public void exibirResumo() {
		System.out.println(numero + " - " + filme.getNome() + " | " + tipo);
	}
}