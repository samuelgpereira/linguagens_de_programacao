public class Programador {
    private String nome;
    private Linguagem[] linguagem;
    private int nivel_cafeina;
    private SistemaOperacional[] sistema_operacional;

    public Programador(String nome, Linguagem[] linguagem, int nivel_cafeina, SistemaOperacional[] sistema_operacional) {
        this.nome = nome;
        this.linguagem = linguagem;
        this.nivel_cafeina = nivel_cafeina;
        this.sistema_operacional = sistema_operacional;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Linguagem[] getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(Linguagem[] linguagem) {
        this.linguagem = linguagem;
    }

    public int getNivel_cafeina() {
        return nivel_cafeina;
    }

    public void setNivel_cafeina(int nivel_cafeina) {
        this.nivel_cafeina = nivel_cafeina;
    }

    public SistemaOperacional[] getSistema_operacional() {
        return sistema_operacional;
    }

    public void setSistema_operacional(SistemaOperacional[] sistema_operacional) {
        this.sistema_operacional = sistema_operacional;
    }

    public static void main(String[] args) {
        Linguagem[] lingua = { new Linguagem("Java"), new Linguagem("Python") };
        SistemaOperacional[] sistema = { new SistemaOperacional("Linux"), new SistemaOperacional("Windows") };

        Programador p = new Programador("Inocencio Coitadinho", lingua, 8, sistema);

        System.out.println("Nome: " + p.getNome());
        System.out.println("Nível de cafeína: " + p.getNivel_cafeina());
        System.out.println("Linguagem: " + p.getLinguagem()[0].getNome());
        System.out.println("Sistema operacional: " + p.getSistema_operacional()[0].getNome());
    }
}