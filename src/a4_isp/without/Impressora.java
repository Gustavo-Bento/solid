package a4_isp.without;

public class Impressora implements Equipamento {

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento...");
    }

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando documento...");
    }

    @Override
    public void enviarFax() {
        throw new UnsupportedOperationException(
                "Impressora não suporta envio de fax."
        );
    }
}
