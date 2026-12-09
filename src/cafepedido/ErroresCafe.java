package cafepedido;

// Excepción cuando el código del producto no existe en el menú
class ProductoNoExisteEx extends Exception {
    public ProductoNoExisteEx(String msg) {
        super(msg);
    }
}

// Excepción cuando la cantidad pedida es 0, negativa o supera el límite
class CantidadInvalidaEx extends Exception {
    public CantidadInvalidaEx(String msg) {
        super(msg);
    }
}