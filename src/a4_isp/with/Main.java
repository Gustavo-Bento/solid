package a4_isp.with;

public class Main {

    public static void main(String[] args) {

        Impressora impressora = new Impressora();
        impressora.imprimir();

        Scanner scanner = new Scanner();
        scanner.digitalizar();

        Multifuncional multifuncional = new Multifuncional();
        multifuncional.imprimir();
        multifuncional.digitalizar();
        multifuncional.enviarFax();
    }
}
