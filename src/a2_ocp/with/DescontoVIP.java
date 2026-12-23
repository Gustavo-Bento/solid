package a2_ocp.with;

public class DescontoVIP implements Desconto{

    @Override
    public double calcular(double valor){
        return valor * 0.25;
    }
}
