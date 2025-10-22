public class Producto {
    // Atributos de la clase
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private String categoria;
    private String codigo;
    private boolean disponible;
    
    // Constructor por defecto
    public Producto() {
        this.nombre = "";
        this.descripcion = "";
        this.precio = 0.0;
        this.stock = 0;
        this.categoria = "";
        this.codigo = "";
        this.disponible = false;
    }
    
    // Constructor con parámetros
    public Producto(String nombre, String descripcion, double precio, int stock, 
                   String categoria, String codigo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.codigo = codigo;
        this.disponible = stock > 0;
    }
    
    // Métodos getter
    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public int getStock() {
        return stock;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    // Métodos setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("El precio no puede ser negativo");
        }
    }
    
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
            this.disponible = stock > 0;
        } else {
            System.out.println("El stock no puede ser negativo");
        }
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    // Métodos de funcionalidad
    public void actualizarStock(int cantidad) {
        if (this.stock + cantidad >= 0) {
            this.stock += cantidad;
            this.disponible = this.stock > 0;
        } else {
            System.out.println("No se puede reducir el stock por debajo de 0");
        }
    }
    
    public void venderProducto(int cantidad) {
        if (cantidad <= this.stock && cantidad > 0) {
            this.stock -= cantidad;
            this.disponible = this.stock > 0;
            System.out.println("Se vendieron " + cantidad + " unidades de " + this.nombre);
        } else {
            System.out.println("No hay suficiente stock para la venta");
        }
    }
    
    public double calcularPrecioConDescuento(double porcentajeDescuento) {
        if (porcentajeDescuento >= 0 && porcentajeDescuento <= 100) {
            return this.precio * (1 - porcentajeDescuento / 100);
        } else {
            System.out.println("El porcentaje de descuento debe estar entre 0 y 100");
            return this.precio;
        }
    }
    
    public boolean verificarDisponibilidad() {
        return this.stock > 0;
    }
    
    // Método toString para mostrar información del producto
    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", categoria='" + categoria + '\'' +
                ", codigo='" + codigo + '\'' +
                ", disponible=" + disponible +
                '}';
    }
    
    // Método main para probar la clase
    public static void main(String[] args) {
        // Crear un producto de ejemplo
        Producto producto1 = new Producto("Laptop", "Laptop gaming de alta gama", 1200.0, 10, 
                                        "Electrónicos", "LAP001");
        
        // Mostrar información del producto
        System.out.println("Información del producto:");
        System.out.println(producto1);
        
        // Probar algunos métodos
        System.out.println("\nPrecio con 10% de descuento: $" + producto1.calcularPrecioConDescuento(10));
        
        // Vender algunos productos
        producto1.venderProducto(3);
        System.out.println("\nStock después de la venta: " + producto1.getStock());
        
        // Verificar disponibilidad
        System.out.println("¿Está disponible? " + producto1.verificarDisponibilidad());
    }
}