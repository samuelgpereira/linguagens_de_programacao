/*Dado um array:
int[] numeros= { 15, 8, 32, 4, 19, 27, 11 };
Utilizando `for-each`, descubra:

Maior: 32
Menor: 4
*/

public class Main {
    public static void main(String[] args) {
        int[] numeros = { 15, 8, 32, 4, 19, 27, 11 };

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int numero : numeros) {
            if (numero > maior) {
                maior = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
    
}
