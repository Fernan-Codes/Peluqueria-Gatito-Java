import java.util.Scanner;

public class mainPeluqueria {
    // arreglo para almacenar la información [cite: 34]
    private static mascota[] listaMascotas = new mascota[50];
    private static int contadorMascotas = 0;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        peluqueria peluqueriagatito = new peluqueria(110, 150, 200);
        int opcion;

        do { 
            System.out.println("\n==========================================");
            System.out.println("\tPeluqueria El Gatito UwU");
            System.out.println("==========================================");
            System.out.println("1. Registro de mascota");
            System.out.println("2. Listado de mascotas");
            System.out.println("3. Salida de mascota");
            System.out.println("4. Ganancia del día");
            System.out.println("5. Salir");
            System.out.println("------------------------------------------");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    registrarMascota(entrada, peluqueriagatito);
                    break;
                case 2:
                    mostrarListado();
                    break;
                case 3:
                    buscarMascota(entrada);
                    break;
                case 4:
                    calcularGanancias();
                    break;
                case 5:
                    System.out.println("\n==========================================");
                    System.out.println("\tGracias por visitarnos <3");
                    System.out.println("\tRegrese Pronto..! o no? UWU");
                    System.out.println("==========================================\n");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    public static void registrarMascota(Scanner entrada, peluqueria p) {
        if (contadorMascotas < listaMascotas.length) {
            System.out.println("\n==========================================");
            System.out.println("\tServicios Disponibles");
            System.out.println("==========================================");
            System.out.println("1. Corte de Uñas ---- $110.00");
            System.out.println("2. Corte de Pelo ---- $150.00");
            System.out.println("3. Baño ------------- $200.00");
            System.out.println("4. Servicio Completo - $" + p.getServicioCompleto() + ".00");
            System.out.println("----------------------------------------");
            System.out.print("Seleccione un servicio: ");
            int servicios = entrada.nextInt();
            entrada.nextLine(); // Limpiar buffer

            String tipo = "";
            double precio = 0;

            // Switch para seleccionar el servicio solicitado 
            switch (servicios) {
                case 1:
                    tipo = "Corte de Uñas";
                    precio = p.getCostoUñas();
                    break;
                case 2:
                    tipo = "Corte de Pelo";
                    precio = p.getCostoCortePelo();
                    break;
                case 3:
                    tipo = "Baño";
                    precio = p.getCostoBaño();
                    break;
                case 4:
                    tipo = "Servicio Completo";
                    precio = p.getServicioCompleto();
                    break;
                default:
                    System.out.println("Opción no válida.");
                    return;
            }

            // Guardamos el resultado del registro en el arreglo de mascotas
            listaMascotas[contadorMascotas] = registrar(entrada, tipo, precio);
            
            // Imprimimos el ticket de la mascota recién registrada
            imprimir(listaMascotas[contadorMascotas]);
            contadorMascotas++;
            //System.out.println("¡Mascota registrada con éxito!"); ---> este mensaje se omite porque el ticket ya confirma el registro exitoso.
            } else {
            System.out.println("Error: El arreglo está lleno.");
        }
    }

    public static mascota registrar(Scanner entrada, String tipo, double precio) {
        //datos del dueño
        System.out.println("==========================================");
        System.out.println("\t < -- Datos del Dueño -- >");
        System.out.println("==========================================");
        System.out.print("Nombre del dueño: ");
        String dueño = entrada.nextLine();
        System.out.print("Teléfono: ");
        String telefono = entrada.nextLine();
        dueñoDeMascota cli = new dueñoDeMascota(dueño, telefono);
        System.out.println("==========================================");

        //datos de la mascota
        System.out.println("==========================================");
        System.out.println("\t < - Datos de la Mascota - >");
        System.out.println("==========================================");
        System.out.print("Nombre de la mascota: ");
        String nombre = entrada.nextLine();
        System.out.print("Raza: ");
        String raza = entrada.nextLine();
        System.out.println("==========================================\n");

        return new mascota(nombre, raza, tipo, precio, cli);
    }

    public static void imprimir(mascota mascota) { //imprimir el tiket de la mascota registrada
        System.out.println("\n==========================================");
        System.out.println("\tTiket de Registro UwU");
        System.out.println("==========================================");
        System.out.println(mascota.toString());
        System.out.println("------------------------------------------");
        System.out.println("\t¡Mascota registrada con éxito!");
    }

    public static void mostrarListado() { //imprimir el listado de mascotas registradas en el sistema
        System.out.println("\n==========================================");
        System.out.println("\tListado de mascotas Registradas");
        System.out.println("-------------------------------------------");
        for (int i = 0; i < contadorMascotas; i++) {
            System.out.println((i+1) + ". " + listaMascotas[i].getNombre() + " (esta en " + listaMascotas[i].getServicio() + ")");
        }
        System.out.println("==========================================");
    }

    public static void buscarMascota(Scanner entrada) { // Buscar una mascota por su nombre
        System.out.print("Nombre de la mascota a buscar: ");
        String buscar = entrada.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < contadorMascotas; i++) {
            // Buscar por nombre 
            if (listaMascotas[i].getNombre().equalsIgnoreCase(buscar)) {
                System.out.println("\n==========================================");
                System.out.println("\t < - Salida de Mascota - >");
                System.out.println("-------------------------------------------");
                System.out.println(listaMascotas[i].toString());
                System.out.println("------------------------------------------");
                System.out.println("\t¡Gracias por su Preferencia!");
                encontrado = true;
                System.out.println("==========================================\n");
            }
        }
        if (!encontrado) System.out.println("La mascota '" + buscar + "' no se encuentra en el registro.");
    }

    public static void calcularGanancias() {
        double total = 0;
        for (int i = 0; i < contadorMascotas; i++) {
            total += listaMascotas[i].getCosto(); // Suma total del pago 
        }
        System.out.println("\n==========================================");
        System.out.println("\tGANANCIA TOTAL DEL DÍA: $");
        System.out.println("------------------------------------------");
        System.out.println("Ganancia total del día: $" + total);
        System.out.println("==========================================");
    }
}