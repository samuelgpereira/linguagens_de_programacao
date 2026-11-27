/*Dado:
String[] produtos = { "Mouse", "Teclado", "Monitor", "Notebook", "Impressora" };
int[] estoque = { 10, 3, 0, 5, 2 };

Utilize os dois arrays para produzir:

Mouse       → 10 unidades
Teclado     → 3 unidades
Monitor     → SEM ESTOQUE
Notebook    → 5 unidades
Impressora  → 2 unidades*/
public class Main {
    public static void main(String[] args) {
        String[] produtos = { "Mouse", "Teclado", "Monitor", "Notebook", "Impressora" };
        int[] estoque = { 10, 3, 0, 5, 2 };

        for (int i = 0; i < produtos.length; i++) {
            String produto = produtos[i];
            int quantidade = estoque[i];

            if (quantidade > 0) {
                System.out.println(produto + ": " + quantidade + " unidades");
            } else {
                System.out.println(produto + ": SEM ESTOQUE");
            }
        }
    }
    
}
