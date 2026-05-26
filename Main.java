import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner vsc = new Scanner(System.in);
        GestionVehiculos gestion = new GestionVehiculos();
        int opcion = 0;

        do {
            System.out.println("\n====================================");
            System.out.println("      REGISTRO DE VEHICULOS");
            System.out.println("====================================");
            System.out.println("1. Registrar vehiculo");
            System.out.println("2. Mostrar vehiculos");
            System.out.println("3. Buscar vehiculo por placa");
            System.out.println("4. Mostrar vehiculos por marca");
            System.out.println("5. Salir");
            System.out.print("\nSeleccione una opcion: ");

            try {
                opcion = Integer.parseInt(vsc.nextLine());
                
                switch (opcion) {
                    case 1:
                        System.out.println("\n--- Registrar Nuevo Vehiculo ---");
                        System.out.print("Placa: ");
                        String placa = vsc.nextLine();
                        System.out.print("Marca: ");
                        String marca = vsc.nextLine();
                        System.out.print("Modelo: ");
                        String modelo = vsc.nextLine();
                        System.out.print("Año: ");
                        int anio = Integer.parseInt(vsc.nextLine());
                        System.out.print("Color: ");
                        String color = vsc.nextLine();
                        System.out.print("Precio: ");
                        double precio = Double.parseDouble(vsc.nextLine());

                        Vehiculo nuevo = new Vehiculo(placa, marca, modelo, anio, color, precio);
                        if (gestion.registrarVehiculo(nuevo)) {
                            System.out.println("Vehículo registrado con exito.");
                        } else {
                            System.out.println("Error: Ya existe un vehiculo registrado con esa placa.");
                        }
                        break;

                    case 2:
                        System.out.println("\n--- Lista de Vehiculos Disponibles ---");
                        ArrayList<Vehiculo> todos = gestion.getListaVehiculos();
                        if (todos.isEmpty()) {
                            System.out.println("No hay vehiculos registrados en el sistema.");
                        } else {
                            todos.forEach(System.out::println);
                        }
                        break;

                    case 3:
                        System.out.println("\n--- Buscar por Placa ---");
                        System.out.print("Ingrese la placa a buscar: ");
                        String placaBuscar = vsc.nextLine();
                        Vehiculo encontrado = gestion.buscarPorPlaca(placaBuscar);
                        if (encontrado != null) {
                            System.out.println("\nVehiculo encontrado:");
                            System.out.println(encontrado);
                        } else {
                            System.out.println("No se encontro ningun vehiculo con la placa: " + placaBuscar.toUpperCase());
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Buscar por Marca ---");
                        System.out.print("Ingrese la marca: ");
                        String marcaBuscar = vsc.nextLine();
                        ArrayList<Vehiculo> porMarca = gestion.buscarPorMarca(marcaBuscar);
                        if (porMarca.isEmpty()) {
                            System.out.println("No se encontraron vehiculos de la marca: " + marcaBuscar);
                        } else {
                            System.out.println("\nVehiculos de la marca " + marcaBuscar + ":");
                            porMarca.forEach(System.out::println);
                        }
                        break;

                    case 5:
                        System.out.println("\nSaliendo del sistema... Adios!");
                        break;

                    default:
                        System.out.println("Opcion no valida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un dato numerico valido cuando se le solicite.");
            }
            
        } while (opcion != 5);

        vsc.close();
    }
}