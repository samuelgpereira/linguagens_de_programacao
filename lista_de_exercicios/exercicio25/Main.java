/*Utilize:

String[] alunos= {"Ana","Carlos","Mariana","João","Pedro"};

double[] notas= {8.5,5.0,9.0,3.5,7.0};

Mostre:
Ana      → Aprovado
Carlos   → Recuperação
Mariana  → Aprovado
João     → Reprovado
Pedro    → Aprovado*/
public class Main {
    public static void main(String[] args) {
        String[] alunos = {"Ana", "Carlos", "Mariana", "João", "Pedro"};
        double[] notas = {8.5, 5.0, 9.0, 3.5, 7.0};

        for (int i = 0; i < alunos.length; i++) {
            String aluno = alunos[i];
            double nota = notas[i];

            if (nota >= 7.0) {
                System.out.println(aluno + ": Aprovado");
            } else if (nota >= 5.0) {
                System.out.println(aluno + ": Recuperacao");
            } else {
                System.out.println(aluno + ": Reprovado");
            }
        }
    }
    
}
