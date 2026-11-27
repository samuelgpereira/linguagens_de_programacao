import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private List<Pedido> pedidos;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.pedidos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public void adicionarPedido(Pedido pedido) {
        this.pedidos.add(pedido);
    }

    public static void main(String[] args) {
        Categoria informatica = new Categoria("Informatica", "Computadores e perifericos");
        Categoria livros = new Categoria("Livros", "Livros de literatura brasileira");
        Categoria jogos = new Categoria("Jogos", "Jogos de tabuleiro");

        Produto dixit = new Produto("Jogo DixIt", 150.00, jogos);
        Produto mouse = new Produto("Mouse sem fio", 80.00, informatica);
        Produto capitaes = new Produto("Capitaes da areia", 30.00, livros);

        Pedido pedido1 = new Pedido(1, "25/11/2026");
        pedido1.adicionarProduto(dixit);
        pedido1.adicionarProduto(mouse);

        Pedido pedido2 = new Pedido(2, "26/11/2026");
        pedido2.adicionarProduto(capitaes);

        Cliente cliente = new Cliente("Samuel Pereira", "458.156.769-00");
        cliente.adicionarPedido(pedido1);
        cliente.adicionarPedido(pedido2);

        System.out.println("Cliente: " + cliente.getNome() + " (CPF: " + cliente.getCpf() + ")");

        for (Pedido solicitacao : cliente.getPedidos()) {
            System.out.println("Pedido numero " + solicitacao.getNumero() + " - Data: " + solicitacao.getData());
            for (Produto prod : solicitacao.getProdutos()) {
                System.out.println("  - " + prod.getNome()
                        + " (R$ " + prod.getPreco() + ")"
                        + " - Categoria: " + prod.getCategoria().getNome());
            }
        }
    }
}
