import java.util.Scanner;

// Classe para representar uma solicitação (Pilha) ou cliente (Fila)
class Elemento {
    String id;
    String descricao; // usado para histórico
    String dataHora;  // usado para histórico
    String nome;      // usado para fila
    String motivo;    // usado para fila

    // cria o objeto vazio e os métodos-fábrica setam os campos necessários.
    private Elemento() {
    }

    // Método-fábrica para criar elemento de histórico
    public static Elemento novoHistorico(String id, String descricao, String dataHora) {
        Elemento e = new Elemento();
        e.id = id;
        e.descricao = descricao;
        e.dataHora = dataHora;
        return e;
    }

    // Método-fábrica para criar elemento de cliente (fila)
    public static Elemento novoCliente(String id, String nome, String motivo) {
        Elemento e = new Elemento();
        e.id = id;
        e.nome = nome;
        e.motivo = motivo;
        return e;
    }
}

// Nó da lista encadeada
class Node {
    Elemento elemento;
    Node proximo;

    Node(Elemento elemento) {
        this.elemento = elemento;
        this.proximo = null;
    }
}

// Classe Pilha – Histórico de solicitações
class Pilha {
    private Node topo = null;

    // Adicionar solicitação
    public void empilhar(Elemento elemento) {
        Node novo = new Node(elemento);
        novo.proximo = topo;
        topo = novo;
    }

    // Remover solicitação
    public Elemento desempilhar() throws Exception {
        if (estaVazia()) {
            throw new Exception("Histórico vazio!");
        }
        Elemento e = topo.elemento;
        topo = topo.proximo;
        return e;
    }

    // Verificar se a pilha está vazia
    public boolean estaVazia() {
        return topo == null;
    }

    // Exibir histórico (do topo para baixo)
    public void exibirHistorico() {
        if (estaVazia()) {
            System.out.println("Histórico vazio!");
            return;
        }
        Node atual = topo;
        System.out.println("\n=== Histórico de Solicitações (do mais recente ao mais antigo) ===");
        while (atual != null) {
            System.out.println("ID: " + atual.elemento.id +
                    " | Descrição: " + atual.elemento.descricao +
                    " | Data/Hora: " + atual.elemento.dataHora);
            atual = atual.proximo;
        }
    }
}

// Classe Fila – Ordem de atendimento
class Fila {
    private Node frente = null;
    private Node tras = null;

    // Adicionar cliente à fila
    public void enfileirar(Elemento elemento) {
        Node novo = new Node(elemento);
        if (estaVazia()) {
            frente = tras = novo;
        } else {
            tras.proximo = novo;
            tras = novo;
        }
    }

    // Atender o próximo cliente (retira da frente)
    public Elemento desenfileirar() throws Exception {
        if (estaVazia()) {
            throw new Exception("Fila vazia!");
        }
        Elemento e = frente.elemento;
        frente = frente.proximo;
        if (frente == null) tras = null;
        return e;
    }

    // Verificar se a fila está vazia
    public boolean estaVazia() {
        return frente == null;
    }

    // Exibir fila (da frente para o fim)
    public void exibirFila() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return;
        }
        Node atual = frente;
        System.out.println("\n=== Fila de Atendimento (da frente para o fim) ===");
        while (atual != null) {
            System.out.println("ID: " + atual.elemento.id +
                    " | Nome: " + atual.elemento.nome +
                    " | Motivo: " + atual.elemento.motivo);
            atual = atual.proximo;
        }
    }
}

// Classe principal — SALVE COMO SistemaAtendimento.java
public class SistemaAtendimento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pilha historico = new Pilha();
        Fila fila = new Fila();

        int opcao = -1;

        do {
            System.out.println("\n=== MENU DE ATENDIMENTO ===");
            System.out.println("1 - Adicionar solicitação ao histórico");
            System.out.println("2 - Remover última solicitação (desfazer)");
            System.out.println("3 - Mostrar histórico");
            System.out.println("4 - Adicionar cliente à fila");
            System.out.println("5 - Atender próximo cliente");
            System.out.println("6 - Mostrar fila de atendimento");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            // trate entrada para evitar exceção se digitar letra
            try {
                opcao = sc.nextInt();
            } catch (Exception ex) {
                System.out.println("Entrada inválida. Digite um número.");
                sc.nextLine(); // limpar buffer
                continue;
            }
            sc.nextLine(); // consumir newline

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("ID da solicitação: ");
                        String idH = sc.nextLine();
                        System.out.print("Descrição: ");
                        String desc = sc.nextLine();
                        System.out.print("Data/Hora: ");
                        String data = sc.nextLine();
                        historico.empilhar(Elemento.novoHistorico(idH, desc, data));
                        System.out.println("Solicitação adicionada ao histórico.");
                        break;

                    case 2:
                        Elemento removido = historico.desempilhar();
                        System.out.println("Removido do histórico: " + removido.id);
                        break;

                    case 3:
                        historico.exibirHistorico();
                        break;

                    case 4:
                        System.out.print("ID do cliente: ");
                        String idC = sc.nextLine();
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Motivo: ");
                        String motivo = sc.nextLine();
                        fila.enfileirar(Elemento.novoCliente(idC, nome, motivo));
                        System.out.println("Cliente adicionado à fila.");
                        break;

                    case 5:
                        Elemento atendido = fila.desenfileirar();
                        System.out.println("Atendido: " + atendido.nome + " (ID: " + atendido.id + ")");
                        // opcional: registrar atendimento no histórico
                        System.out.print("Deseja registrar este atendimento no histórico? (s/n): ");
                        String resp = sc.nextLine();
                        if (resp.length() > 0 && (resp.charAt(0) == 's' || resp.charAt(0) == 'S')) {
                            System.out.print("Digite descrição para o histórico: ");
                            String descAt = sc.nextLine();
                            System.out.print("Data/Hora do atendimento: ");
                            String dtAt = sc.nextLine();
                            historico.empilhar(Elemento.novoHistorico("AT-" + atendido.id, descAt, dtAt));
                            System.out.println("Atendimento registrado no histórico.");
                        }
                        break;

                    case 6:
                        fila.exibirFila();
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}
