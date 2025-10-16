
package Ejercicio1;

public class Principal {
    public static void main(String[] args) {
// -1
        Producto bananas = new Producto("001", "Bananas", 1000, 5, Producto.CategoriaProducto.ALIMENTOS);
        Producto iphone = new Producto("002", "iPhone 14 Pro Max", 2500, 1, Producto.CategoriaProducto.ELECTRONICA);
        Producto pantalones = new Producto("003", "Pantalones Con Corte Ancho", 1200, 1, Producto.CategoriaProducto.ROPA);
        Producto heladera = new Producto("004", "Heladera con pantalla", 5000, 1, Producto.CategoriaProducto.HOGAR);
        Producto playstation = new Producto("005", "Playstation 5", 3500, 1, Producto.CategoriaProducto.ELECTRONICA);
        Inventario tiendaTodo = new Inventario();

        tiendaTodo.agregarProducto(bananas);
        tiendaTodo.agregarProducto(iphone);
        tiendaTodo.agregarProducto(pantalones);
        tiendaTodo.agregarProducto(heladera);
        tiendaTodo.agregarProducto(playstation);
// -2
        System.out.println("*-----2-----*");
        tiendaTodo.listarProductos();
// -3
        System.out.println("*-----3-----*");
        tiendaTodo.buscarProductoPorId("004");
        //Probamos producto que no existe
        tiendaTodo.buscarProductoPorId("006");
// -4
        System.out.println("*-----4-----*");
        //Filtramos y mostramos productos
        tiendaTodo.filtrarPorCategoria(Producto.CategoriaProducto.ELECTRONICA);
// -5
        System.out.println("*-----5-----*");
        //Listamos productos antes de eliminar
        tiendaTodo.listarProductos();
        System.out.println("*------------------------------*");
        //Listamos productos
        tiendaTodo.eliminarProducto("003");
        tiendaTodo.listarProductos();
// -6
        System.out.println("*-----6-----*");
        //Actualizamos stock de Play id 005.
        tiendaTodo.actualizarStock("005", 3);
        tiendaTodo.buscarProductoPorId("005");
        System.out.println("*------------------------------*");
        tiendaTodo.listarProductos();
// -7
        System.out.println("*-----7-----*");
        tiendaTodo.obtenerTotalStock();
// -8
        System.out.println("*-----8-----*");
        tiendaTodo.obtenerProductoConMayorStock();
// -9
        System.out.println("*-----9-----*");
        tiendaTodo.filtrarProductosPorPrecio(1000, 3000);
// - 10
        System.out.println("*-----10-----*");
        tiendaTodo.mostrarCategoriasDisponibles();
        System.out.println("*------------------------------*");
    }
    
}
