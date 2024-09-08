import java.util.Scanner;

public class Servidor extends Computador {
    private int numeroHD;
    private String tipoMemoria;
    private String marcaMemoria;
    private int capacidadeMemoria;
    private String tipoGabinete;
    private String marcaGabinete;
    private String tipoFonte;
    private String marcaFonte;
    private int potenciaFonte;

    public Servidor() {
    }

    public Servidor(String marca, double preco, int quantidade) {
        super(marca, preco, quantidade);
    }

    public Servidor(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria);
    }

    public Servidor(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
    }

    public Servidor(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD, int numeroHD, int capacidadeMemoria, String tipoGabinete, String marcaGabinete, String tipoFonte, String marcaFonte, int potenciaFonte) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
        this.numeroHD = numeroHD;
        this.capacidadeMemoria = capacidadeMemoria;
        this.tipoGabinete = tipoGabinete;
        this.marcaGabinete = marcaGabinete;
        this.tipoFonte = tipoFonte;
        this.marcaFonte = marcaFonte;
        this.potenciaFonte = potenciaFonte;
    }

    public int getNumeroHD() {
        return numeroHD;
    }

    public void setNumeroHD(int numeroHD) {
        this.numeroHD = numeroHD;
    }

    public int getCapacidadeMemoria() {
        return capacidadeMemoria;
    }

    public void setCapacidadeMemoria(int capacidadeMemoria) {
        this.capacidadeMemoria = capacidadeMemoria;
    }

    public String getTipoGabinete() {
        return tipoGabinete;
    }

    public void setTipoGabinete(String tipoGabinete) {
        this.tipoGabinete = tipoGabinete;
    }

    public String getMarcaGabinete() {
        return marcaGabinete;
    }

    public void setMarcaGabinete(String marcaGabinete) {
        this.marcaGabinete = marcaGabinete;
    }

    public String getTipoFonte() {
        return tipoFonte;
    }

    public void setTipoFonte(String tipoFonte) {
        this.tipoFonte = tipoFonte;
    }

    public String getMarcaFonte() {
        return marcaFonte;
    }

    public void setMarcaFonte(String marcaFonte) {
        this.marcaFonte = marcaFonte;
    }

    public int getPotenciaFonte() {
        return potenciaFonte;
    }

    public void setPotenciaFonte(int potenciaFonte) {
        this.potenciaFonte = potenciaFonte;
    }

    @Override
    public void imprimir() {
        System.out.println("Servidor:");
        System.out.println("Marca: " + marca);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Slots de Memória: " + slotsMemoria);
        System.out.println("Tipo de Memória: " + tipoMemoria);
        System.out.println("Marca da Memória: " + marcaMemoria);
        System.out.println("Capacidade da Memória: " + capacidadeMemoria);
        System.out.println("Tipo de HD: " + tipoHD);
        System.out.println("Marca do HD: " + marcaHD);
        System.out.println("Capacidade do HD: " + capacidadeHD);
        System.out.println("Número de HDs: " + numeroHD);
        System.out.println("Tipo de Gabinete: " + tipoGabinete);
        System.out.println("Marca do Gabinete: " + marcaGabinete);
        System.out.println("Tipo de Fonte: " + tipoFonte);
        System.out.println("Marca da Fonte: " + marcaFonte);
        System.out.println("Potência da Fonte: " + potenciaFonte);
    }

    @Override
    public void cadastrar() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Marca: ");
        marca = scanner.nextLine();

        System.out.print("Preço: ");
        preco = scanner.nextDouble();

        System.out.print("Quantidade: ");
        quantidade = scanner.nextInt();

        System.out.print("Slots de Memória: ");
        slotsMemoria = scanner.nextInt();

        System.out.print("Tipo de Memória: ");
        tipoMemoria = scanner.next();

        System.out.print("Marca da Memória: ");
        marcaMemoria = scanner.next();

        System.out.print("Capacidade da Memória: ");
        capacidadeMemoria = scanner.nextInt();

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Número de HDs: ");
        numeroHD = scanner.nextInt();

        System.out.print("Tipo de Gabinete: ");
        tipoGabinete = scanner.next();

        System.out.print("Marca do Gabinete: ");
        marcaGabinete = scanner.next();

        System.out.print("Tipo de Fonte: ");
        tipoFonte = scanner.next();

        System.out.print("Marca da Fonte: ");
        marcaFonte = scanner.next();

        System.out.print("Potência da Fonte: ");
        potenciaFonte = scanner.nextInt();
    }

    @Override
    public void entrada() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os dados do Servidor:");

        System.out.print("Marca: ");
        marca = scanner.nextLine();

        System.out.print("Preço: ");
        preco = scanner.nextDouble();

        System.out.print("Quantidade: ");
        quantidade = scanner.nextInt();

        System.out.print("Slots de Memória: ");
        slotsMemoria = scanner.nextInt();

        System.out.print("Tipo de Memória: ");
        tipoMemoria = scanner.next();

        System.out.print("Marca da Memória: ");
        marcaMemoria = scanner.next();

        System.out.print("Capacidade da Memória: ");
        capacidadeMemoria = scanner.nextInt();

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Número de HDs: ");
        numeroHD = scanner.nextInt();

        System.out.print("Tipo de Gabinete: ");
        tipoGabinete = scanner.next();

        System.out.print("Marca do Gabinete: ");
        marcaGabinete = scanner.next();

        System.out.print("Tipo de Fonte: ");
        tipoFonte = scanner.next();

        System.out.print("Marca da Fonte: ");
        marcaFonte = scanner.next();

        System.out.print("Potência da Fonte: ");
        potenciaFonte = scanner.nextInt();
    }
}