package Ejercicio1;
public class Producto {
//Atributos de producto
    private String id;
    private String nombre;
    private double precio;
    private int cantidad;
    private CategoriaProducto categoria;


//Creo constructor
    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

//Enum de categorias de productos
    public enum CategoriaProducto {
        ALIMENTOS("Productos comestibles"),
        ELECTRONICA("Dispositivos electrónicos"),
        ROPA("Prendas de vestir"),
        HOGAR("Artículos para el hogar");

//Le agregamos una descripcion como atributo para que permita ese formato en enum
    private final String descripcion;

//Hago un constructor
    CategoriaProducto(String descripcion) {
        this.descripcion = descripcion;
    }

//Hacemos un getter
    public String getDescripcion() {
        return descripcion;
    }
    }
//Otro getter para poder usarlo en buscarProductoPorId
    public String getId() {
        return id;
    }

//Setter para actualizar el stock
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
//Getter para obtener el total del stock
    public int getStock() {
        return cantidad;
    }

//Getter para filtrar por categoria
    public CategoriaProducto getCategoria() {
        return categoria;
    }

//Getter para filtrar por precio
    public double getPrecio() {
        return precio;
    }

//Getter para conseguir el nombre
    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", NOMBRE: " + nombre + ", PRECIO:" + precio + ", CANTIDAD:" + cantidad
                + ", CATEGORIA:" + categoria;
    }
}
