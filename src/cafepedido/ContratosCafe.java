package cafepedido;

// Interfaz para productos que se preparan y entregan al cliente
interface Preparable {
    public void preparar(int cant, boolean extra) throws CantidadInvalidaEx;
    public double entregar(int cant, boolean extra) throws CantidadInvalidaEx;
}

// Interfaz para productos que aceptan algún extra o ajuste
interface Personalizable {
    public boolean admiteExtra();
    public String detalleExtra(boolean extra);
}