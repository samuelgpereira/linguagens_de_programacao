import java.util.ArrayList;
import java.util.List;

public class Carro {
    private String modelo;
    private int ano;
    private Motor motor;
    private List<Acessorio> acessorios;

    public Carro(String modelo, int ano, Motor motor) {
        this.modelo = modelo;
        this.ano = ano;
        this.motor = motor;
        this.acessorios = new ArrayList<>();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public List<Acessorio> getAcessorios() {
        return acessorios;
    }

    public void setAcessorios(List<Acessorio> acessorios) {
        this.acessorios = acessorios;
    }

    public void adicionarAcessorio(Acessorio acessorio) {
        this.acessorios.add(acessorio);
    }

    public static void main(String[] args) {
        Motor motor = new Motor("Flex, 2.0", 175);
        Carro carro = new Carro("Corolla", 2024, motor);

        carro.adicionarAcessorio(new Acessorio("Ar-condicionado", 3700.00));
        carro.adicionarAcessorio(new Acessorio("Som automotivo", 1500.00));
        carro.adicionarAcessorio(new Acessorio("Câmera de ré", 850.00));

        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Ano: " + carro.getAno());
        System.out.println("Motor: " + carro.getMotor().getTipo() + " - " + carro.getMotor().getPotencia() + " CV");
        System.out.println("Acessórios:");
        for (Acessorio a : carro.getAcessorios()) {
            System.out.println("- " + a.getNome() + ": R$ " + a.getPreco());
        }
    }
}