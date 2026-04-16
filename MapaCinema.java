package trabalhoJava;

public class MapaCinema {

    private char[][] assentos;
    private int linhas, colunas;

    // Construtor: cria o mapa de assentos com base no tamanho da sala
    public MapaCinema(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;

        assentos = new char[linhas][colunas];

        // Aqui a gente inicializa todos os assentos como livres ('L')
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                assentos[i][j] = 'L';
            }
        }
    }

    // Método para exibir o mapa do cinema no console
    public void mostrarMapa() {
    	System.out.println("\n             🎬 TELA 🎬        ");
        System.out.println("      ═══════════════════════");

        // Mostra os números das colunas
        System.out.print("\n      Col:");
        for (int j = 0; j < colunas; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();

        // Aqui a gente percorre a matriz e mostra os assentos
        for (int i = 0; i < linhas; i++) {
            System.out.printf("  Linha %2d ", i);
            for (int j = 0; j < colunas; j++) {
                System.out.print("[" + assentos[i][j] + "]");
            }
            System.out.println();
        }

        System.out.println("\n  [L] Livre   [X] Ocupado");
    }

    // Para verificar se a posição digitada existe dentro da sala
    public boolean isCoordenadasValidas(int linha, int coluna) {
        return linha >= 0 && linha < linhas && coluna >= 0 && coluna < colunas;
    }

    // Verifica se o assento está livre
    // O assento só vai poder ser reservado se for 'L'
    public boolean isAssentoLivre(int linha, int coluna) {

        // Primeiro valida se a posição existe
        if (linha >= 0 && linha < linhas && coluna >= 0 && coluna < colunas) {
            return assentos[linha][coluna] == 'L';
        }

        // Se não for válido, retorna falso direto
        return false;
    }

    // Reserva o assento e marca como 'X'
    public void reservarAssento(int linha, int coluna) {

        // Aqui a gente verifica se ainda está livre antes de reservar
    	// Se sim, reserva e troca pra ocupado 'X'
        if (assentos[linha][coluna] == 'L') {

            assentos[linha][coluna] = 'X';
            
         // Mostra o mapa atualizado depois da reserva
            mostrarMapa();

            System.out.println("\n✅ Assento reservado com sucesso!\n");

            
        } else {
            // Caso já esteja ocupado
            System.out.println("\nO assento já está ocupado. Escolha um assento livre.\n");
        }
    }
}