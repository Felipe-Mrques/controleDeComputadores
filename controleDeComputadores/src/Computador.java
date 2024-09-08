public abstract class Computador {
    protected String marca;
    protected double preco;
    protected int quantidade;
    protected int slotsMemoria;
    protected String tipoMemoria;
    protected String marcaMemoria;
    protected String tipoHD;
    protected String marcaHD;
    protected int capacidadeHD;

    public Computador() {
    }

    public Computador(String marca, double preco, int quantidade) {
        this.marca = marca;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Computador(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria) {
        this(marca, preco, quantidade);
        this.slotsMemoria = slotsMemoria;
        this.tipoMemoria = tipoMemoria;
        this.marcaMemoria = marcaMemoria;
    }

    public Computador(String marca, double preco, int quantidade, int slotsMemoria, String tipoMemoria, String marcaMemoria, String tipoHD, String marcaHD, int capacidadeHD) {
        this(marca, preco, quantidade, slotsMemoria, tipoMemoria, marcaMemoria);
        this.tipoHD = tipoHD;
        this.marcaHD = marcaHD;
        this.capacidadeHD = capacidadeHD;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getSlotsMemoria() {
        return slotsMemoria;
    }

    public void setSlotsMemoria(int slotsMemoria) {
        this.slotsMemoria = slotsMemoria;
    }

    public String getTipoMemoria() {
        return tipoMemoria;
    }

    public void setTipoMemoria(String tipoMemoria) {
        this.tipoMemoria = tipoMemoria;
    }

    public String getMarcaMemoria() {
        return marcaMemoria;
    }

    public void setMarcaMemoria(String marcaMemoria) {
        this.marcaMemoria = marcaMemoria;
    }

    public String getTipoHD() {
        return tipoHD;
    }

    public void setTipoHD(String tipoHD) {
        this.tipoHD = tipoHD;
    }

    public String getMarcaHD() {
        return marcaHD;
    }

    public void setMarcaHD(String marcaHD) {
        this.marcaHD = marcaHD;
    }

    public int getCapacidadeHD() {
        return capacidadeHD;
    }

    public void setCapacidadeHD(int capacidadeHD) {
        this.capacidadeHD = capacidadeHD;
    }

    public abstract void imprimir();
    public abstract void cadastrar();
    public abstract void entrada();
}