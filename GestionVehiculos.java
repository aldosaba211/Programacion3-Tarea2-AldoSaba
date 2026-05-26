import java.util.ArrayList;

public class GestionVehiculos {
    private ArrayList<Vehiculo> listaVehiculos;

    // Constructor
    public GestionVehiculos() {
        this.listaVehiculos = new ArrayList<>();
    }

    public boolean registrarVehiculo(Vehiculo vehiculo) {

        if (buscarPorPlaca(vehiculo.getPlaca()) != null) {
            return false; // La placa ya existe
        }
        listaVehiculos.add(vehiculo);
        return true;
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    // Buscar vehiculo por placa
    public Vehiculo buscarPorPlaca(String placa) {

        for (Vehiculo v : listaVehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null; // No encontrado
    }

    // Mostrar vehiculos por marca
    public ArrayList<Vehiculo> buscarPorMarca(String marca) {
        ArrayList<Vehiculo> filtrados = new ArrayList<>();

        for (Vehiculo v : listaVehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca)) {
                filtrados.add(v);
            }
        }
        return filtrados;
    }
}
