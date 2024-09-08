import java.util.Scanner;

public class Desktop extends Computador {
    private int placasVideo;
    private String marcaPlacaVideo;
    private String tipoGabinete;
    private String marcaGabinete;
    private String tipoFonte;
    private String marcaFonte;
    private int potenciaFonte;

    public Desktop() {
    }

    public Desktop(String marca, double preco, int quantidade) {
        super(marca, preco, quantidade);
    }

    public Desktop(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria);
    }

    public Desktop(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
    }

    public Desktop(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD, int placasVideo, String marcaPlacaVideo, String tipoGabinete, String marcaGabinete, String tipoFonte, String marcaFonte, int potenciaFonte) {
        super(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria, tipoHD, marcaHD, capacidadeHD);
        this.placasVideo = placasVideo;
        this.marcaPlacaVideo = marcaPlacaVideo;
        this.tipoGabinete = tipoGabinete;
        this.marcaGabinete = marcaGabinete;
        this.tipoFonte = tipoFonte;
        this.marcaFonte = marcaFonte;
        this.potenciaFonte = potenciaFonte;
    }

    public int getPlacasVideo() {
        return placasVideo;
    }

    public void setPlacasVideo(int placasVideo) {
        this.placasVideo = placasVideo;
    }

    public String getMarcaPlacaVideo() {
        return marcaPlacaVideo;
    }

    public void setMarcaPlacaVideo(String marcaPlacaVideo) {
        this.marcaPlacaVideo = marcaPlacaVideo;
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
        System.out.println("Desktop:");
        System.out.println("Marca: " + marca);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Slots de Memória: " + slotsMemoria);
        System.out.println("Tipo de Memória: " + tipoMemoria);
        System.out.println("Marca da Memória: " + marcaMemoria);
        System.out.println("Tipo de HD: " + tipoHD);
        System.out.println("Marca do HD: " + marcaHD);
        System.out.println("Capacidade do HD: " + capacidadeHD);
        System.out.println("Placas de Vídeo: " + placasVideo);
        System.out.println("Marca da Placa de Vídeo: " + marcaPlacaVideo);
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

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Placas de Vídeo: ");
        placasVideo = scanner.nextInt();

        System.out.print("Marca da Placa de Vídeo: ");
        marcaPlacaVideo = scanner.next();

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

        System.out.println("Digite os dados do Desktop:");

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

        System.out.print("Tipo de HD: ");
        tipoHD = scanner.next();

        System.out.print("Marca do HD: ");
        marcaHD = scanner.next();

        System.out.print("Capacidade do HD: ");
        capacidadeHD = scanner.nextInt();

        System.out.print("Placas de Vídeo: ");
        placasVideo = scanner.nextInt();

        System.out.print("Marca da Placa de Vídeo: ");
        marcaPlacaVideo = scanner.next();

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