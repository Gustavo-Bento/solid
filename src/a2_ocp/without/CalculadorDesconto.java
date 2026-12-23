package a2_ocp.without;

public class CalculadorDesconto {

    public double calcular(String tipoCliente, double valor){

        if (tipoCliente.equals("COMUM")){
            return valor * 0.05;
        }

        else if (tipoCliente.equals("VIP")){
            return valor * 0.15;
        }

        return 0;
    }
}
