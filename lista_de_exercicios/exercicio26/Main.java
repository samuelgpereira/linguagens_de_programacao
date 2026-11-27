/*O programa possui:

Alunos
Notas

E apresenta:
===== RELATÓRIO =====

Ana       8.5  APROVADO
Carlos    5.0  RECUPERAÇÃO
Mariana   9.0  APROVADO
João      3.5  REPROVADO

Média da turma: 6.5
Maior nota: 9.0
Menor nota: 3.5*/
public class Main {
    public static void main(String[] args) {
        String[] alunos = {"Ana", "Carlos", "Mariana", "João", "Pedro"};
        double[] notas = {8.5, 5.0, 9.0, 3.5, 7.0};

        double somaNotas = 0;
        double maiorNota = notas[0];
        double menorNota = notas[0];

        System.out.println("===== RELATÓRIO =====");
        for (int i = 0; i < alunos.length; i++) {
            String aluno = alunos[i];
            double nota = notas[i];

            if (nota >= 7.0) {
                System.out.printf("%-10s %.1f APROVADO%n", aluno, nota);
            } else if (nota >= 5.0) {
                System.out.printf("%-10s %.1f RECUPERAÇÃO%n", aluno, nota);
            } else {
                System.out.printf("%-10s %.1f REPROVADO%n", aluno, nota);
            }

            somaNotas += nota;

            if (nota > maiorNota) {
                maiorNota = nota;
            }
            if (nota < menorNota) {
                menorNota = nota;
            }
        }

        double mediaTurma = somaNotas / alunos.length;
        System.out.printf("%nMédia da turma: %.1f%n", mediaTurma);
        System.out.printf("Maior nota: %.1f%n", maiorNota);
        System.out.printf("Menor nota: %.1f%n", menorNota);
    }
    
}
