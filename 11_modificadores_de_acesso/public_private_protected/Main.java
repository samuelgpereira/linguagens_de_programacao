public class Main {
    public static void main(String[] args){
        Pessoa p = new Pessoa();

        p.nome = "Maria";
        p.setIdade(30);//Necessário fazer o set, pois a idade é privada. Sem o set, não teria acesso a informação

        System.out.println(p.nome);
        System.out.println(p.getIdade());//Necessário usar o get, pois idade é privada
    }
    
}
