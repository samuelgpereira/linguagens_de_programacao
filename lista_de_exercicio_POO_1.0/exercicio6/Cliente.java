import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private List<Endereco> enderecos;
    private List<Telefone> telefones;
    private List<Email> emails;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.enderecos = new ArrayList<>();
        this.telefones = new ArrayList<>();
        this.emails = new ArrayList<>();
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

    public List<Endereco> getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(List<Endereco> enderecos) {
        this.enderecos = enderecos;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public List<Email> getEmails() {
        return emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    public void adicionarEndereco(Endereco endereco) {
        this.enderecos.add(endereco);
    }

    public void adicionarTelefone(Telefone telefone) {
        this.telefones.add(telefone);
    }

    public void adicionarEmail(Email email) {
        this.emails.add(email);
    }

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Antonio Nunes", "867.587.541-12");

        cliente.adicionarEndereco(new Endereco("Rua dos bobos", 0, "Centro", "Tatuí",
                "18270-000", "Torre 2, Apto 103", "Condomínio Veredas do Vale"));
        cliente.adicionarEndereco(new Endereco("Av. Brasil", 121, "Jardim Planalto", "Tatuí",
                "18530-000", "Sala 3", "Prédio Comercial Planalto"));

        cliente.adicionarTelefone(new Telefone("15", "99745-2574"));
        cliente.adicionarTelefone(new Telefone("15", "3322-7912"));

        cliente.adicionarEmail(new Email("antonio.nunes2@gmail.com", "Pessoal"));
        cliente.adicionarEmail(new Email("financeiro@industriavital.com", "Trabalho"));

        System.out.println("Cliente: " + cliente.getNome() + " (CPF: " + cliente.getCpf() + ")");

        System.out.println("Endereços:");
        for (Endereco end : cliente.getEnderecos()) {
            System.out.println("- " + end.getRua() + ", " + end.getNumero()
                    + " - " + end.getBairro() + " - " + end.getCidade());
            System.out.println("  CEP: " + end.getCep()
                    + " | Complemento: " + end.getComplemento());
            System.out.println("  Ponto de referência: " + end.getPontoReferencia());
        }

        System.out.println("Telefones:");
        for (Telefone contato : cliente.getTelefones()) {
            System.out.println("- (" + contato.getDdd() + ") " + contato.getNumero());
        }

        System.out.println("E-mails:");
        for (Email em : cliente.getEmails()) {
            System.out.println("- " + em.getEndereco() + " (" + em.getTipo() + ")");
        }
    }
}
