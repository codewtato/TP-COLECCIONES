package Ejercicio1;
import java.util.ArrayList;
import java.util.List;

import Ejercicio1.Producto.CategoriaProducto;

public class Inventario {
//Especifico que el inventario es un ArrayList con productos
    ArrayList<Producto> productos;

//Hago el constructor
    public Inventario() {
        productos = new ArrayList<>();
    }
//Metodo para agregar un producto usando .add y le pasamos como parametro el producto llamado p en este caso
    public void agregarProducto(Producto p) {
        productos.add(p);
    }

//Usamos foreach para recorrer toda la lista y hacemos un print para mostrar en consola
    public void listarProductos() {
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
//Otro foreach con un if dentro, compara los id, si son iguales devuelve el producto llamado p en este caso
    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                System.out.println("Producto ENCONTRADO! " + p);
                return p;
            }
        }
        System.out.println("NO SE ENCONTRO UN PRODUCTO CON ESE ID, INTENTA DENUEVO.");
        return null;
    }

    public void eliminarProducto(String id) {
//Descubri algo buenisimo, es removeIf, sirve para remover si coinciden los ID
        productos.removeIf(p -> p.getId().equals(id));
    }

//Metodo para actualizar stock, hacemos uso de buscarproductoId 
    public void actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
        }
    }

//Metodo para filtrar por categoria, usamos for each y un getter para comparar
    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria().equals(categoria)) {
                resultado.add(p);
                System.out.println("Categoría seleccionada: [" + p.getCategoria() + "]" +
                   "\nProducto encontrado: " + p );
            }
        }
        return resultado;

    }
//Metodo para obtyener el total del stock, inicializamos un entero en 0, usamos for each para recorrer toda la lista y vamos guardando ese recorrido en el entero.
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getStock();
        }
        System.out.println("-- Hay un total de " + total + " Productos! --");
        return total;
    }

//Metodo para saber cual es el producto con mayor stock, primero devolvemos null si no hay nada, despues en la variable max guardamos el producto que mas stock tiene
//en un if usamos los getter y lo comparamos, el actual y el que tenemos guardado en max.
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        Producto max = productos.get(0);
        for (Producto p : productos) {
            if (p.getStock() > max.getStock()) {
                max = p;
            }
        }
        System.out.println("El producto con mayor stock es " + max);
        return max;
    }

//Metodo para filtrar productos por precio, creamos un arraylist y la guardamos en resultado, hacemos un for each que recorra toda la lista de productos y
//se guarda en p, dentro de ese for tenemos un if que compara el minimo y el maximo para poder darte un precio dentro de ese rango
    public List<Producto> filtrarProductosPorPrecio(double min, double max) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                resultado.add(p);
            }
        }
        System.out.println("Estos son los productos entre el rango de precio ingresado \n" + resultado);
        return resultado;
    }

//Metodo simprle con un for each que recorre toda la lista y muestra las categorias que existen
public void mostrarCategoriasDisponibles() {
    System.out.println("Categorías disponibles:\n");
    for (CategoriaProducto categoria : CategoriaProducto.values()) {
        System.out.println("- " + categoria.name() + ": " + categoria.getDescripcion());
    }
}
}
