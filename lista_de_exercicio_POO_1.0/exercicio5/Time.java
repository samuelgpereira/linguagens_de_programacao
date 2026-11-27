import java.util.ArrayList;
import java.util.List;

public class Time {
    private String nome;
    private String cidade;
    private EquipeTecnica equipeTecnica;
    private List<Jogador> jogadores;

    public Time(String nome, String cidade, EquipeTecnica equipeTecnica) {
        this.nome = nome;
        this.cidade = cidade;
        this.equipeTecnica = equipeTecnica;
        this.jogadores = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public EquipeTecnica getEquipeTecnica() {
        return equipeTecnica;
    }

    public void setEquipeTecnica(EquipeTecnica equipeTecnica) {
        this.equipeTecnica = equipeTecnica;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public void setJogadores(List<Jogador> jogadores) {
        this.jogadores = jogadores;
    }

    public void adicionarJogador(Jogador jogador) {
        this.jogadores.add(jogador);
    }

    public static void main(String[] args) {
        Tecnico tecnico = new Tecnico("Carlos Silva", 15);

        EquipeTecnica equipe = new EquipeTecnica("Comissão Técnica Principal", tecnico);
        equipe.adicionarMembro(new Membro("João Souza", "Preparador físico"));
        equipe.adicionarMembro(new Membro("Ana Lima", "Fisioterapeuta"));
        equipe.adicionarMembro(new Membro("Pedro Costa", "Preparador de goleiros"));

        Time time = new Time("SC Corinthians Paulista", "Sao Paulo", equipe);
        time.adicionarJogador(new Jogador("Hugo Souza", "Goleiro", 1.88, 27));
        time.adicionarJogador(new Jogador("Gustavo Henrique", "Zagueiro", 1.85, 30));
        time.adicionarJogador(new Jogador("Gabriel Paulista", "Zagueiro", 1.83, 31));
        time.adicionarJogador(new Jogador("Matheuzinho", "Lateral Direito", 1.75, 25));
        time.adicionarJogador(new Jogador("Matheus Bidu", "Lateral Esquerdo", 1.70, 28));
        time.adicionarJogador(new Jogador("André", "Volante", 1.78, 21));
        time.adicionarJogador(new Jogador("Memphis Depay", "Meio Campo", 1.70, 32));
        time.adicionarJogador(new Jogador("Rodrigo Garro", "Meio Campo", 1.78, 23));
        time.adicionarJogador(new Jogador("Breno Bidon", "Meio Campo", 1.75, 20));
        time.adicionarJogador(new Jogador("Kaio Cesar", "Atacante", 1.78, 23));
        time.adicionarJogador(new Jogador("Yuri Alberto", "Atacante", 1.78, 25));

        System.out.println("Time: " + time.getNome() + " (" + time.getCidade() + ")");

        System.out.println("Jogadores:");
        for (Jogador atleta : time.getJogadores()) {
            System.out.println("- " + atleta.getNome() + " (" + atleta.getPosicao() + ")"
                    + " - Altura: " + atleta.getAltura() + " m"
                    + " - Idade: " + atleta.getIdade() + " anos");
        }

        EquipeTecnica comissao = time.getEquipeTecnica();
        System.out.println("Equipe técnica: " + comissao.getNome());
        System.out.println("Técnico: " + comissao.getTecnico().getNome()
                + " (" + comissao.getTecnico().getAnosExperiencia() + " anos de experiência)");
        System.out.println("Membros:");
        for (Membro membros : comissao.getMembros()) {
            System.out.println("- " + membros.getNome() + " (" + membros.getFuncao() + ")");
        }
    }
}