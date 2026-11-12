import java.util.List;
import java.util.ArrayList;

public class Main {
private static List<Professor> professores = new ArrayList<>();
private static List<Aluno> alunos = new ArrayList<>();

public static void main(String[] args){
    professores.add(new Professor ("Aeronauta"));
    professores.add(new Professor ("Joaquim"));

    alunos.add(new Aluno ("Del Lokon Piron"));
    alunos.add(new Aluno ("Miranata Filoxitina"));

    for (Professor prof : professores) {
        System.out.println("Nome do professor: " + prof.getNome());
    }
    for (Aluno aluno : alunos){
        System.out.println("Nome do aluno: " + aluno.getNome());
    }

    }
    
}
