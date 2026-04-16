package trabalhoJava;

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {

    public static void main(String args[]) {

        Scanner teclado = new Scanner(System.in);

        // Objeto responsável por armazenar produtos da lanchonete
        Lanchonete lanchonete = new Lanchonete();

        // Lista que guarda todos os ingressos comprados
        ArrayList<Ingresso> ingressos = new ArrayList<>();

        // ================= FILMES =================
        Filme f1 = new Filme("Interstellar", 169, 8.7, "Ficção Científica | Drama | Aventura");
        Filme f2 = new Filme("Toy Story 3", 103, 8.7, "Animação | Comédia | Família");
        Filme f3 = new Filme("Vingadores: Ultimato", 181, 8.4, "Ação | Aventura | Fantasia");
        Filme f4 = new Filme("Coraline", 100, 7.7, "Animação | Fantasia | Suspense");
        Filme f5 = new Filme("Coringa", 122, 8.4, "Drama | Crime | Thriller");

        // ================= SALAS =================
        // Cada sala recebe: número, tipo, filme e tamanho (linhas x colunas)
        Sala[] salas = {
                new Sala(1, "2D", f1, 10, 5),
                new Sala(2, "3D", f2, 8, 8),
                new Sala(3, "2D", f3, 10, 10),
                new Sala(4, "VIP", f4, 5, 5),
                new Sala(5, "3D", f5, 8, 8)
        };

        int opcao;

        // Loop principal do sistema (menu)
        do {
            opcao = menu(teclado);

            switch (opcao) {
                case 1:
                    // Mostra todos os filmes disponíveis
                    mostrarCatalogo(salas);
                    break;

                case 2:
                    // Fluxo de compra de ingresso + escolha de assento
                    comprarIngresso(teclado, salas, ingressos);
                    break;

                case 3:
                    // Acessa a lanchonete
                    menuLanchonete(teclado, lanchonete);
                    break;

                case 4:
                    // Mostra resumo final da compra
                    mostrarResumo(ingressos, lanchonete);
                    break;

                case 0:
                    System.out.println("\nSaindo do programa...");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

        teclado.close();
    }

    // ================= MENU =================
    public static int menu(Scanner teclado) {

        System.out.println("\n▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
        System.out.println("     🎬 BILHETERIA CINE UVA");
        System.out.println("▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");

        System.out.println("\n1 - Ver catálogo");
        System.out.println("2 - Comprar ingresso");
        System.out.println("3 - Ver cardápio da lanchonete");
        System.out.println("4 - Finalizar e ver resumo da compra");
        System.out.println("0 - Sair");

        System.out.print("\nEscolha: ");
        int opcao = teclado.nextInt();
        teclado.nextLine(); // limpa buffer

        return opcao;
    }

    // ================= CATÁLOGO =================
    public static void mostrarCatalogo(Sala[] salas) {

        // Percorre todas as salas e exibe o filme de cada uma
        for (Sala s : salas) {
            s.getFilme().exibeCatalogo();
        }
    }

    // ================= COMPRA =================
    public static void comprarIngresso(Scanner teclado, Sala[] salas, ArrayList<Ingresso> ingressos) {

        System.out.println("\nEscolha o filme:\n");

        // Lista filmes com preço baseado no tipo da sala
        for (int i = 0; i < salas.length; i++) {
            double preco = 0;

            if(salas[i].getTipo().equals("VIP")) preco = 50.0;
            else if(salas[i].getTipo().equals("3D")) preco = 35.0;
            else preco = 25.0;

            System.out.println((i + 1) + " - " + salas[i].getFilme().getNome() +
                    " [" + salas[i].getTipo() + "] - R$ " + preco);
        }

        System.out.print("\nEscolha: ");
        int escolha = teclado.nextInt() - 1;

        // Validação da escolha
        if (escolha < 0 || escolha >= salas.length) {
            System.out.println("\nOpção inválida! Voltando ao menu.");
            return;
        }

        Sala sala = salas[escolha];
        boolean reservado = false;

        // Loop até o usuário escolher um assento válido
        while (!reservado) {

            sala.getMapa().mostrarMapa();

            System.out.print("\nEscolha a Coluna: ");
            int coluna = teclado.nextInt();

            System.out.print("Escolha a Linha: ");
            int linha = teclado.nextInt();

            // Validação do assento
            if (!sala.getMapa().isCoordenadasValidas(linha, coluna)) {
                System.out.println("Assento inválido!");
            } else if (sala.getMapa().isAssentoLivre(linha, coluna)) {

                // Reserva o assento
                sala.getMapa().reservarAssento(linha, coluna);

                // Cria ingresso e adiciona na lista
                Ingresso ing = new Ingresso(
                        sala.getFilme().getNome(),
                        sala.getTipo(),
                        "[" + linha + "][" + coluna + "]"
                );

                ingressos.add(ing);
                reservado = true;

            } else {
                System.out.println("\nOcupado!");
            }
        }
    }

    // ================= LANCHONETE =================
    public static void menuLanchonete(Scanner teclado, Lanchonete lanchonete) {
    	
    	boolean naLanchonete = true;
        while (naLanchonete) {

            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║   🍿 LANCHONETE CINE UVA      ║");
            System.out.println("╚══════════════════════════════╝");

            System.out.println("\n1 - Pipoca");
            System.out.println("2 - Bebida");
            System.out.println("3 - Combo");
            System.out.println("4 - Voltar");

            System.out.print("\nEscolha: ");
            int op = teclado.nextInt();
            teclado.nextLine();

            switch (op) {

            case 1:
                System.out.println("\n── 🍿 PIPOCA ──\n");
                System.out.println("Sabor:");
                System.out.println("\n1 - Salgada");
                System.out.println("2 - Doce");
       
                System.out.print("\nEscolha o sabor: ");
                int sabor = teclado.nextInt();

                String nomeSabor;
                if (sabor == 1) nomeSabor = "Salgada";
                else if (sabor == 2) nomeSabor = "Doce";
                else {System.out.println("\nSabor inválido! Voltando ao menu.");
                break;
                }

                System.out.println("\nTamanho:");
                System.out.println("\n1 - Pequena  ........... R$ 12,00");
				System.out.println("2 - Média    ........... R$ 18,00");
				System.out.println("3 - Grande   ........... R$ 24,00");
				System.out.println("4 - Família  ........... R$ 30,00");
				
				System.out.print("\nEscolha o tamanho: ");
                int t = teclado.nextInt();

                String tam = "";
                double preco = 0;

                if (t == 1) { tam = "Pequena"; preco = 12; }
                else if (t == 2) { tam = "Média"; preco = 18; }
                else if (t == 3) { tam = "Grande"; preco = 24; }
                else if (t == 4) { tam = "Família"; preco = 30; }
                else { System.out.println("\nTamanho inválido! Voltando ao menu.");
                break;
                }

                Pipoca p = new Pipoca("Pipoca", tam, preco, nomeSabor);
                lanchonete.adicionarProduto(p);
                p.exibirDetalhes();
                System.out.println("\n✅ Adicionado ao pedido!");
                break;

            case 2:
                System.out.println("\n── 🥤 BEBIDA ──\n");
                System.out.println("1 - Refrigerante");
                System.out.println("2 - Suco");
                System.out.println("3 - Água");
                
                System.out.print("\nEscolha a bebida: ");
                int tipo = teclado.nextInt();

                String tipoB = "";
                String saborB = "";

                if (tipo == 1) {
                    tipoB = "Refrigerante";
                    System.out.println("\nSabor:");
                    System.out.println("\n1 - Coca-Cola \n2 - Guaraná Antarctica \n3 - Sprite");

                    System.out.print("\nEscolha o sabor: ");
                    int s = teclado.nextInt();

                    if (s == 1) saborB = "Coca-Cola";
                    else if (s == 2) saborB = "Guaraná";
                    else if (s == 3) saborB = "Sprite";
                    else {System.out.println("\nSabor inválido! Voltando ao menu.");
                    break;
                    }

                } else if (tipo == 2) {
                    tipoB = "Suco";
                    System.out.println("\nSabor:");
					System.out.println("\n1 - Laranja \n2 - Uva \n3 - Maracujá");
					
					System.out.print("\nEscolha o sabor: ");
                    int s = teclado.nextInt();

                    if (s == 1) saborB = "Laranja";
                    else if (s == 2) saborB = "Uva";
                    else if (s == 3) saborB = "Maracujá";
                    else break;

                } else if (tipo == 3) {
                    tipoB = "Água";
                    saborB = "Natural";
                } else {System.out.println("\nBebida inválida! Voltando ao menu."); 
                break;
                }

                System.out.println("\nTamanho:");
                System.out.println("\n1 - Pequeno (300ml)  ... R$  8,00 \n2 - Médio   (500ml)  ... R$ 12,00 \n3 - Grande  (700ml)  ... R$ 16,00");
                
                System.out.print("\nEscolha o tamanho: ");
                int tb = teclado.nextInt();

                String tamB = "";
                double precoB = 0;

                if (tb == 1) { tamB = "300ml"; precoB = 8; }
                else if (tb == 2) { tamB = "500ml"; precoB = 12; }
                else if (tb == 3) { tamB = "700ml"; precoB = 16; }
                else { System.out.println("\nTamanho inválido! Voltando ao menu.");
                break;
                }

                Bebida b = new Bebida("Bebida", tamB, precoB, tipoB, saborB);
                lanchonete.adicionarProduto(b);
                b.exibirDetalhes();
                System.out.println("\n✅ Adicionado ao pedido!");
                break;

            case 3:
                System.out.println("\n── 🎁 COMBOS ──\n");
                System.out.println("1 - Combo 1: Pipoca Média Salgada + Refri Médio(Coca-Cola) ..... R$ 25,00");
				System.out.println("2 - Combo 2: Pipoca Grande Doce + Suco Médio(Laranja) .......... R$ 28,00");
				System.out.println("3 - Combo 3: Pipoca Família Salgada + Refri Grande(Coca-Cola) .. R$ 38,00");
				
				System.out.print("\nEscolha o combo: ");
                int c = teclado.nextInt();

                Combo combo = null;

                if (c == 1)
                    combo = new Combo("Combo1", 25,
                            new Pipoca("Pipoca","Média",18,"Salgada"),
                            new Bebida("Bebida","500ml",12,"Refrigerante","Coca-Cola"));
                else if (c == 2)
                    combo = new Combo("Combo2", 28,
                            new Pipoca("Pipoca","Grande",24,"Doce"),
                            new Bebida("Bebida","500ml",12,"Suco","Laranja"));
                else if (c == 3)
                    combo = new Combo("Combo3", 38,
                            new Pipoca("Pipoca","Família",30,"Salgada"),
                            new Bebida("Bebida","700ml",16,"Refrigerante","Coca-Cola"));

                if (combo != null) {
                    lanchonete.adicionarProduto(combo);
                    combo.exibirDetalhes();
                    System.out.println("\n✅ Adicionado ao pedido!");
                }

                break;

            case 4:
                System.out.println("\nVoltando para o menu...");
                naLanchonete = false;
                break;

            default:
                System.out.println("\nOpção inválida!");
                break;
            }
        }
    }

    // ================= RESUMO =================
    public static void mostrarResumo(ArrayList<Ingresso> ingressos, Lanchonete lanchonete) {
    	
    	if (ingressos.isEmpty() && lanchonete.getProdutos().isEmpty()) {
    	    System.out.println("\nCarrinho vazio! Adicione algo antes de finalizar.");
    	} else {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║     🧾 RESUMO DA COMPRA       ║");
        System.out.println("╚══════════════════════════════╝");

        double totalIngressos = 0;

        System.out.println("\n🎟 INGRESSOS:\n");
        for (Ingresso i : ingressos) {
            i.exibirDetalhes();
            totalIngressos += i.getPreco();
        }
        System.out.println("--------------------------------------------------------------------------");
        
        System.out.println("\n🍿 LANCHONETE:");
        for (Produto p : lanchonete.getProdutos()) {
            p.exibirDetalhes();
        }
        System.out.println("--------------------------------------------------------------------------");

        double total = totalIngressos + lanchonete.calcularTotal();

        System.out.println("\n══════════════════════════════");
        System.out.println("💰 TOTAL: R$ " + total + "0");
        System.out.println("Obrigado e bom filme! 🎬");
        System.out.println("══════════════════════════════\n");
    }
  }
}