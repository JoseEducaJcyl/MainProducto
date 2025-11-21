//  Clase Main con el metodo main para ejecutar el codigo
public  class Main {
    public static void main(String[] args) {
        // Se crea un objeto producto
        Producto producto = new Producto("Producto", 100.00);
        // Se prueba el metodo y la excepcion
        producto.actualizarPrecio(-100.0);
        producto.actualizarPrecio(50.0);
        System.out.println(producto.toString());
    }
}