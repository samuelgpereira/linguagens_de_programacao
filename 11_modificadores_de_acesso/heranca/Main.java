public class Main {
    public static void main(String[] args){
        Dog cao = new Dog();
        Cat gato = new Cat();

        cao.nome = "Pipoca";
        gato.nome = "Jubileu";

        cao.som();
        gato.som();

        cao.dormir();
        gato.dormir();

        cao.acordar();
        gato.acordar();
    }
    
}
