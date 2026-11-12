import java.util.List;//Importando o pacote do Java de List
import java.util.ArrayList;//Importando o pacote do Java de List
public class Main {
    private static List<Professor> professor = new ArrayList<>();
    public static void main(String[] args) {
        professor.add(new Professor("Amarillo"));
        professor.add(new Professor("Inocencio"));
        professor.add(new Professor("Jubileu"));

        for(Professor prof : professor){
            System.out.println("Nome: " +prof.getNome());
        }

        

    }
}