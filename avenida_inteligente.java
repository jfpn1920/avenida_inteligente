import java.util.Scanner;
public class avenida_inteligente {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] tramos = new String[10];
        String[] ubicaciones = new String[10];
        int[] velocidades = new int[10];
        int[] vehiculos = new int[10];
        String[] traficos = new String[10];
        String[] semaforos = new String[10];
        double[] congestiones = new double[10];
        int total = 0;
        int opcion;
        //-------------------------------------------//
        //--|menu_principal_de_avenida_inteligente|--//
        //-------------------------------------------//
        do {
            System.out.println("menu principal de avenida inteligente");
            System.out.println("1) Registrar tramo");
            System.out.println("2) Editar tramo");
            System.out.println("3) Listar tramos");
            System.out.println("4) Buscar tramo");
            System.out.println("5) Eliminar tramo");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //---------------------//
                //--|registrar_tramo|--//
                //---------------------//
                case 1:
                    int id = total + 1;
                    System.out.println("registro del tramo");
                    System.out.println("id del tramo a registrar: " + id);
                    System.out.print("nombre o numero del tramo: ");
                    tramos[total] = entrada.nextLine();
                    System.out.print("ubicacion: ");
                    ubicaciones[total] = entrada.nextLine();
                    System.out.print("limite de velocidad (km/h): ");
                    velocidades[total] = entrada.nextInt();
                    System.out.print("cantidad de vehiculos: ");
                    vehiculos[total] = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("estado del trafico: ");
                    traficos[total] = entrada.nextLine();
                    System.out.print("estado del semaforo: ");
                    semaforos[total] = entrada.nextLine();
                    System.out.print("nivel de congestion (%): ");
                    congestiones[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.println("Tramo registrado correctamente.");
                    total++;
                    break;
                //------------------//
                //--|editar_tramo|--//
                //------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen tramos registrados.");
                        break;
                    }
                    System.out.println("Datos de los tramos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Tramo: " + tramos[i] + " | Ubicacion: " + ubicaciones[i] + " | Velocidad: " + velocidades[i] + " km/h | Vehiculos: " + vehiculos[i] + " | Trafico: " + traficos[i] + " | Semaforo: " + semaforos[i] + " | Congestion: " + congestiones[i] + "%");
                    }
                    System.out.print("Ingrese el ID del tramo: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del tramo");
                        System.out.print("Nuevo nombre o numero del tramo: ");
                        tramos[posicion] = entrada.nextLine();
                        System.out.print("Nueva ubicacion: ");
                        ubicaciones[posicion] = entrada.nextLine();
                        System.out.print("Nuevo limite de velocidad (km/h): ");
                        velocidades[posicion] = entrada.nextInt();
                        System.out.print("Nueva cantidad de vehiculos: ");
                        vehiculos[posicion] = entrada.nextInt();
                        entrada.nextLine();
                        System.out.print("Nuevo estado del trafico: ");
                        traficos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo estado del semaforo: ");
                        semaforos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo nivel de congestion (%): ");
                        congestiones[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.println("Tramo actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-------------------//
                //--|listar_tramos|--//
                //-------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen tramos registrados.");
                    } else {
                        System.out.println("Lista de tramos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Tramo: " + tramos[i] + " | Ubicacion: " + ubicaciones[i] + " | Velocidad: " + velocidades[i] + " km/h | Vehiculos: " + vehiculos[i] + " | Trafico: " + traficos[i] + " | Semaforo: " + semaforos[i] + " | Congestion: " + congestiones[i] + "%");
                        }
                    }
                    break;
                //------------------//
                //--|buscar_tramo|--//
                //------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen tramos registrados.");
                        break;
                    }
                    System.out.println("busqueda de tramo");
                    System.out.print("ingresa la id para buscar tramo: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del tramo encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Tramo: " + tramos[posicion] + " | Ubicacion: " + ubicaciones[posicion] + " | Velocidad: " + velocidades[posicion] + " km/h | Vehiculos: " + vehiculos[posicion] + " | Trafico: " + traficos[posicion] + " | Semaforo: " + semaforos[posicion] + " | Congestion: " + congestiones[posicion] + "%");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------//
                //--|eliminar_tramo|--//
                //--------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen tramos registrados.");
                        break;
                    }
                    System.out.println("Datos de los tramos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Tramo: " + tramos[i] + " | Ubicacion: " + ubicaciones[i] + " | Velocidad: " + velocidades[i] + " km/h | Vehiculos: " + vehiculos[i] + " | Trafico: " + traficos[i] + " | Semaforo: " + semaforos[i] + " | Congestion: " + congestiones[i] + "%");
                    }
                    System.out.print("Ingrese el ID del tramo a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            tramos[i] = tramos[i + 1];
                            ubicaciones[i] = ubicaciones[i + 1];
                            velocidades[i] = velocidades[i + 1];
                            vehiculos[i] = vehiculos[i + 1];
                            traficos[i] = traficos[i + 1];
                            semaforos[i] = semaforos[i + 1];
                            congestiones[i] = congestiones[i + 1];
                        }
                        total--;
                        System.out.println("Tramo eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 6:
                    System.out.println("Gracias por utilizar Avenida Inteligente.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
        entrada.close();
    }
}