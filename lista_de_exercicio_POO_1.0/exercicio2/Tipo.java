//Nome da classe é PascalCase
public class Tipo {
    //snake_case skewer_case
    String nome = "";

    //Método construtor
    public Tipo(String nome){
        this.nome = nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

}
