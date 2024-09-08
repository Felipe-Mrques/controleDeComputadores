import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Aplicacao {
    private List<Desktop> desktops;
    private List<Notebook> notebooks;
    private List<Servidor> servidores;

    public Aplicacao() {
        desktops = new ArrayList<>();
        notebooks = new ArrayList<>();
        servidores = new ArrayList<>();
    }

    public void executar() {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            exibirMenu();
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    cadastrarDesktop();
                    break;
                case 2:
                    cadastrarNotebook();
                    break;
                case 3:
                    cadastrarServidor();
                    break;
                case 4:
                    listarDesktops();
                    break;
                case 5:
                    listarNotebooks();
                    break;
                case 6:
                    listarServidores();
                    break;
                case 0:
                    System.out.println("Encerrando a aplicação...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("----- MENU -----");
        System.out.println("1. Cadastrar Desktop");
        System.out.println("2. Cadastrar Notebook");
        System.out.println("3. Cadastrar Servidor");
        System.out.println("4. Listar Desktops");
        System.out.println("5. Listar Notebooks");
        System.out.println("6. Listar Servidores");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void cadastrarDesktop() {
        Desktop desktop = new Desktop();
        desktop.cadastrar();
        desktops.add(desktop);
        System.out.println("Desktop cadastrado com sucesso!");
    }

    private void cadastrarNotebook() {
        Notebook notebook = new Notebook();
        notebook.cadastrar();
        notebooks.add(notebook);
        System.out.println("Notebook cadastrado com sucesso!");
    }

    private void cadastrarServidor() {
        Servidor servidor = new Servidor();
        servidor.cadastrar();
        servidores.add(servidor);
        System.out.println("Servidor cadastrado com sucesso!");
    }

    private void listarDesktops() {
        System.out.println("----- DESKTOPS -----");
        for (Desktop desktop : desktops) {
            desktop.imprimir();
            System.out.println("--------------------");
        }
    }

    private void listarNotebooks() {
        System.out.println("----- NOTEBOOKS -----");
        for (Notebook notebook : notebooks) {
            notebook.imprimir();
            System.out.println("--------------------");
        }
    }

    private void listarServidores() {
        System.out.println("----- SERVIDORES -----");
        for (Servidor servidor : servidores) {
            servidor.imprimir();
            System.out.println("--------------------");
        }
    }
}