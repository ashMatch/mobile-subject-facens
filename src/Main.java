import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe Abstrata (Abstração)
abstract class Produto {
    private int id;
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(int id, String nome, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters (Encapsulamento)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public abstract void exibirInfo();
}

class Hortalica extends Produto {
    private String tipo;

    public Hortalica(int id, String nome, double preco, int quantidade, String tipo) {
        super(id, nome, preco, quantidade);
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    @Override
    public void exibirInfo() {
        System.out.println("ID: " + getId() +
                " | Nome: " + getNome() +
                " | Tipo: " + tipo +
                " | Preço: R$ " + getPreco() +
                " | Quantidade: " + getQuantidade());
    }
}

class RepositorioHortalica {
    private List<Hortalica> lista = new ArrayList<>();

    public void adicionar(Hortalica h) {
        lista.add(h);
        System.out.println("✅ Hortalica adicionada com sucesso!");
    }

    public void listar() {
        if (lista.isEmpty()) {
            System.out.println("Nenhuma hortalica cadastrada.");
        } else {
            for (Hortalica h : lista) {
                h.exibirInfo();
            }
        }
    }

    public Hortalica buscarPorId(int id) {
        for (Hortalica h : lista) {
            if (h.getId() == id) return h;
        }
        return null;
    }

    public void atualizar(int id, String novoNome, double novoPreco, int novaQuantidade, String novoTipo) {
        Hortalica h = buscarPorId(id);
        if (h != null) {
            h.setNome(novoNome);
            h.setPreco(novoPreco);
            h.setQuantidade(novaQuantidade);
            h.setTipo(novoTipo);
            System.out.println("Hortalica atualizada com sucesso!");
        } else {
            System.out.println("Hortalica não encontrada.");
        }
    }

    public void remover(int id) {
        Hortalica h = buscarPorId(id);
        if (h != null) {
            lista.remove(h);
            System.out.println("Hortalica removida!");
        } else {
            System.out.println("Hortalica não encontrada.");
        }
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RepositorioHortalica repo = new RepositorioHortalica();
        int opcao, id, quantidade;
        String nome, tipo;
        double preco;

        do {
            System.out.println("\n--- MENU HORTALICIAS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("ID: ");
                    id = sc.nextInt();
                    sc.nextLine(); // limpar buffer
                    System.out.print("Nome: ");
                    nome = sc.nextLine();
                    System.out.print("Preço: ");
                    preco = sc.nextDouble();
                    System.out.print("Quantidade: ");
                    quantidade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tipo: ");
                    tipo = sc.nextLine();
                    repo.adicionar(new Hortalica(id, nome, preco, quantidade, tipo));
                    break;

                case 2:
                    repo.listar();
                    break;

                case 3:
                    System.out.print("Digite o ID da hortalica a atualizar: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Novo Nome: ");
                    nome = sc.nextLine();
                    System.out.print("Novo Preço: ");
                    preco = sc.nextDouble();
                    System.out.print("Nova Quantidade: ");
                    quantidade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Novo Tipo: ");
                    tipo = sc.nextLine();
                    repo.atualizar(id, nome, preco, quantidade, tipo);
                    break;

                case 4:
                    System.out.print("Digite o ID da hortalica a remover: ");
                    id = sc.nextInt();
                    repo.remover(id);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
