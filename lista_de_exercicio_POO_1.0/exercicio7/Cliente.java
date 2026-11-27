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
        Categoria informatica = new Categoria("Informática", "Computadores e periféricos");
        Categoria livros = new Categoria("Livros", "Livros técnicos e didáticos");

        Produto teclado = new Produto("Teclado mecânico", 250.00, informatica);
        Produto mouse = new Produto("Mouse sem fio", 90.00, informatica);
        Produto livroJava = new Produto("Livro de Java", 120.00, livros);

        Pedido pedido1 = new Pedido(1, "27/11/2026");
        pedido1.adicionarProduto(teclado);
        pedido1.adicionarProduto(mouse);

        Pedido pedido2 = new Pedido(2, "28/11/2026");
        pedido2.adicionarProduto(livroJava);

        Cliente cliente = new Cliente("Maria Oliveira", "123.456.789-00");
        cliente.adicionarPedido(pedido1);
        cliente.adicionarPedido(pedido2);

        System.out.println("Cliente: " + cliente.getNome() + " (CPF: " + cliente.getCpf() + ")");

        for (Pedido p : cliente.getPedidos()) {
            System.out.println("Pedido nº " + p.getNumero() + " - Data: " + p.getData());
            for (Produto prod : p.getProdutos()) {
                System.out.println("  - " + prod.getNome()
                        + " (R$ " + prod.getPreco() + ")"
                        + " - Categoria: " + prod.getCategoria().getNome());
            }
        }
    }
}
