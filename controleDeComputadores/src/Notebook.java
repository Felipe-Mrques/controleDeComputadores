import java.util.Scanner;

public class Notebook extends Computador {
    private int numeroSlotsMemoria;
    private String tipoMonitor;
    private String marcaMonitor;
    private int resolucaoMonitor;

    public Notebook() {
    }

    public Notebook(String marca, double preco, int quantidade) {
        super(marca, preco, quantidade);
    }

    public Notebook(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria);
    }

    public Notebook(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
    }

    public Notebook(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD, int numeroSlotsMemoria, String tipoMonitor, String marcaMonitor, int resolucaoMonitor) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
        this.numeroSlotsMemoria = numeroSlotsMemoria;
        this.tipoMonitor = tipoMonitor;
        this.marcaMonitor = marcaMonitor;
        this.resolucaoMonitor = resolucaoMonitor;
    }

    public int getNumeroSlotsMemoria() {
        return numeroSlotsMemoria;
    }

    public void setNumeroSlotsMemoria(int numeroSlotsMemoria) {
        this.numeroSlotsMemoria = numeroSlotsMemoria;
    }

    public String getTipoMonitor() {
        return tipoMonitor;
    }

    public void setTipoMonitor(String tipoMonitor) {
        this.tipoMonitor = tipoMonitor;
    }

    public String getMarcaMonitor() {
        return marcaMonitor;
    }

    public void setMarcaMonitor(String marcaMonitor) {
        this.marcaMonitor = marcaMonitor;
    }

    public int getResolucaoMonitor() {
        return resolucaoMonitor;
    }

    public void setResolucaoMonitor(int resolucaoMonitor) {
        this.resolucaoMonitor = resolucaoMonitor;
    }

    @Override
    public void imprimir() {
        System.out.println("Notebook:");
        System.out.println("Marca: " + marca);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Slots de Memória: " + slotsMemoria);
        System.out.println("Tipo de Memória: " + tipoMemoria);
        System.out.println("Marca da Memória: " + marcaMemoria);
        System.out.println("Número de Slots de Memória: " + numeroSlotsMemoria);
        System.out.println("Tipo de HD: " + tipoHD);
        System.out.println("Marca do HD: " + marcaHD);
        System.out.println("Capacidade do HD: " + capacidadeHD);
        System.out.println("Tipo de Monitor: " + tipoMonitor);
        System.out.println("Marca do Monitor: " + marcaMonitor);
        System.out.println("Resolução do Monitor: " + resolucaoMonitor);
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

        System.out.print("Número de Slots de Memória: ");
        numeroSlotsMemoria = scanner.nextInt();

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Tipo de Monitor: ");
        tipoMonitor = scanner.next();

        System.out.print("Marca do Monitor: ");
        marcaMonitor = scanner.next();

        System.out.print("Resolução do Monitor: ");
        resolucaoMonitor = scanner.nextInt();
    }

    @Override
    public void entrada() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os dados do Notebook:");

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

        System.out.print("Número de Slots de Memória: ");
        numeroSlotsMemoria = scanner.nextInt();

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Tipo de Monitor: ");
        tipoMonitor = scanner.next();

        System.out.print("Marca do Monitor: ");
        marcaMonitor = scanner.next();

        System.out.print("Resolução do Monitor: ");
        resolucaoMonitor = scanner.nextInt();
    }
}


