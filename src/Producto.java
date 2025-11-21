// Clase Producto con los atributos, nombre y precio
public class Producto {
    private String nombre;
    private double precio;

    // Declaramos un constructor
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Setters y Getters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Metodo actualizarPrecio que modifica el precio
    public double actualizarPrecio(double nuevoPrecio) throws PrecioInvalidoException {
        if (precio < 0) {
            throw new PrecioInvalidoException("Precio invalido");
        }else {
            precio = nuevoPrecio;
        }
        return precio;
    }

    // Metodo toString para mostrar los datos
    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
