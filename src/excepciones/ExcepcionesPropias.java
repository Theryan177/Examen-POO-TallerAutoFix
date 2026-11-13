package excepciones;
//Clase para crear objetos de este tipo

class Cuenta {

    private String titular;
    private double saldo;    public Cuenta(String titular, double saldo) {
        if (titular == null || titular.isBlank()) {
            //Excepción propia de la clase
            throw new IllegalArgumentException("El titular no puede estar vacio");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    //Con throws de la clase SaldoInsuficienteException le dice al método retirar
    //"Advertencia puede que no puedas retirar el dinero si no hay suficiente" 
    //No quiere decir que no se pueda retirar nunca, si no que este método puede provocar un problema
    public void retirar(double monto) throws SaldoInsuficienteException {
        //Si el monto que quiero retirar es mayor al saldo que tengo
        if (monto > saldo) {
            //Lanza una excepcion del tipo SaldoInsuficienteException, para manejar el error
            //!NOTA: Como este metodo tiene "throws", quiere decir que solo lanzará excepciones de este tipo.
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente para retirar $" + monto, monto - saldo);
        }
        saldo -= monto;
    }
}
//Clase para el manejo de excepciones propias del negocio
//Se extiende de exception que es la clase padre

class SaldoInsuficienteException extends Exception {

    private double faltante;

    public SaldoInsuficienteException(String mensaje, double faltante) {
        super(mensaje);                 //Mensaje del error que se lanzará
        this.faltante = faltante;
    }

    public double getFaltante() {
        return faltante;
    }
}

public class ExcepcionesPropias {

    public static void main(String[] args) {
        Cuenta c = new Cuenta("Ana", 500);
        try {
            c.retirar(200);
            System.out.println("  Retiro de 200 correcto. Saldo: " + c.getSaldo());
            c.retirar(900);
            System.out.println("  esta linea no se ejecuta");
        } catch (SaldoInsuficienteException e) {
            System.out.println("  " + e.getMessage() + " (faltan $" + e.getFaltante() + ")");
        }
    }
}