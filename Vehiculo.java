public class Vehiculo {

    private String placa;
    private String marca;
    private String modelo;
    private int año;
    private String color;
    private double precio;

    public Vehiculo(String placa, String marca, String modelo, int año, String color, double precio) {
        this.placa = placa.toUpperCase(); // Normalizamos a mayúsculas
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
        this.precio = precio;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa.toUpperCase(); }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return año; }
    public void setAnio(int año) { this.año = año; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    // Metodo para mostrar la informacion del vehiculo de forma estetica
    @Override
    public String toString() {
        return String.format("Placa: %-10s | Marca: %-12s | Modelo: %-12s | Año: %d | Color: %-10s | Precio: $%,.2f",
                placa, marca, modelo, año, color, precio);
    }
}
