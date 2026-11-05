public abstract class Animal {
    String nome;

    public abstract void som();//Finalizo com ponto e virgula, pois essa é uma classe abstrata.
    //O código será escrito na classe filha;

    public void acordar(){
        System.out.println("O animal acordou!");
    }
    public void dormir(){
        System.out.println("O animal dormiu!");
    }
    
}
