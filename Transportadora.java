import java.util.Scanner;
interface Transporte {
    double calcularFrete(double peso, double altura, double largura, double distancia);
}
abstract class Veiculo implements Transporte {
    private int anoFabricacao;
    private String marca;
    private String modelo;
    private String propulsao;
    public int getAnoFabricacao() {
        return anoFabricacao;
    }
    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getPropulsao() {
        return propulsao;
    }
    public void setPropulsao(String propulsao) {
        this.propulsao = propulsao;
    }
}
class VeiculoTerrestre extends Veiculo {
    private int qtdeRodas;
    private int qtdePortas;
    private String placa;
    private String chassi;

    public int getQtdeRodas() {
        return qtdeRodas;
    }

    public void setQtdeRodas(int qtdeRodas) {
        this.qtdeRodas = qtdeRodas;
    }

    public int getQtdePortas() {
        return qtdePortas;
    }

    public void setQtdePortas(int qtdePortas) {
        this.qtdePortas = qtdePortas;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {
        return 0;
    }
}

class VeiculoAereo extends Veiculo {
    private String rab;
    private int qtdeMotores;

    public String getRab() {
        return rab;
    }

    public void setRab(String rab) {
        this.rab = rab;
    }

    public int getQtdeMotores() {
        return qtdeMotores;
    }

    public void setQtdeMotores(int qtdeMotores) {
        this.qtdeMotores = qtdeMotores;
    }

    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {
        return 0;
    }
}

class VeiculoFluvial extends Veiculo {
    private String numeroRegistroMarinha;
    private double boca;
    private double caladoAereo;

    public String getNumeroRegistroMarinha() {
        return numeroRegistroMarinha;
    }

    public void setNumeroRegistroMarinha(String numeroRegistroMarinha) {
        this.numeroRegistroMarinha = numeroRegistroMarinha;
    }

    public double getBoca() {
        return boca;
    }

    public void setBoca(double boca) {
        this.boca = boca;
    }

    public double getCaladoAereo() {
        return caladoAereo;
    }

    public void setCaladoAereo(double caladoAereo) {
        this.caladoAereo = caladoAereo;
    }

    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {
        return 0;
    }
}

class Caminhao extends VeiculoTerrestre {
    private int qtdeEixos;
    private double capacidade;
    private String carroceria;

    public int getQtdeEixos() {
        return qtdeEixos;
    }

    public void setQtdeEixos(int qtdeEixos) {
        this.qtdeEixos = qtdeEixos;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    public String getCarroceria() {
        return carroceria;
    }

    public void setCarroceria(String carroceria) {
        this.carroceria = carroceria;
    }

    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {

        double diesel = 6.99;

        return (peso + (altura * largura))
                * (distancia * diesel);
    }
}

class Aviao extends VeiculoAereo {
    private double capacidadeCarga;
    private double mtow;

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getMtow() {
        return mtow;
    }

    public void setMtow(double mtow) {
        this.mtow = mtow;
    }

    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {

        double querosene = 9.99;

        return ((peso * peso) * (altura * largura))
                * (distancia * querosene);
    }
}

class PortaContainer extends VeiculoFluvial {
    private double capacidadeCargaTEU;
    private String categoria;

    public double getCapacidadeCargaTEU() {
        return capacidadeCargaTEU;
    }

    public void setCapacidadeCargaTEU(double capacidadeCargaTEU) {
        this.capacidadeCargaTEU = capacidadeCargaTEU;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    @Override
    public double calcularFrete(double peso, double altura,
                                double largura, double distancia) {
        return (peso + (altura * largura) * distancia);
    }
}
public class Transportadora {

    public static double calcularValorFrete(
            Transporte transporte,
            double peso,
            double altura,
            double largura,
            double distancia) {

        return transporte.calcularFrete(
                peso, altura, largura, distancia);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SISTEMA DE FRETES ===");
        System.out.print("Peso: ");
        double peso = sc.nextDouble();
        System.out.print("Altura: ");
        double altura = sc.nextDouble();
        System.out.print("Largura: ");
        double largura = sc.nextDouble();
        System.out.print("Distancia: ");
        double distancia = sc.nextDouble();
        System.out.println("\nEscolha o transporte:");
        System.out.println("1 - Caminhao");
        System.out.println("2 - Aviao");
        System.out.println("3 - Porta Container");
        int opcao = sc.nextInt();
        Transporte transporte;
        switch (opcao) {

            case 1:
                transporte = new Caminhao();
                break;

            case 2:
                transporte = new Aviao();
                break;

            case 3:
                transporte = new PortaContainer();
                break;

            default:
                System.out.println("Opcao invalida!");
                sc.close();
                return;
        }
        double valor = calcularValorFrete(
                transporte,
                peso,
                altura,
                largura,
                distancia);
        System.out.printf(
                "\nValor do frete: R$ %.2f%n",
                valor);
    }
}