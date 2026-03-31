package modal;

public class consumo {

    private double quilômetros;
    private double litros;

    public consumo() {
        this (0,0);
    }
    
    public consumo(double quilômetros, double litros) {
        this.quilômetros = quilômetros;
        this.litros = litros;
    }

    public double getQuilômetros() {
        return quilômetros;
    }

    public void setQuilômetros(double quilômetros) {
        this.quilômetros = quilômetros;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }
    
    public double getConsumo() {
        return (getQuilômetros() / getLitros());
    }
}