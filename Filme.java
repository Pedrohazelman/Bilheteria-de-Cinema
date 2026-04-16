package trabalhoJava;

public class Filme {

	private String nome, genero;
	private int duracao;
	private double nota;

	// Construtor: inicializa todas as informações do filme
	public Filme(String nome, int duracao, double nota, String genero) {
		setNome(nome);
		setDuracao(duracao);
		setNota(nota);
		setGenero(genero);
	}

	// Getters e Setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public double getNota() {
		return nota;
	}

	public void setNota(double nota) {
		this.nota = nota;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	// Exibe as informações do filme no catálogo
	public void exibeCatalogo() {

	    int horas = getDuracao() / 60;
	    int minutos = getDuracao() % 60;

	    System.out.println("\n🎬 " + getNome());
	    System.out.println("⏱ " + horas + "h " + minutos + "min");
	    System.out.println("⭐ Nota: " + getNota() + "/10");
	    System.out.println("🎭 Gêneros: " + getGenero());
	    System.out.println("────────────────────────────");
	}
}