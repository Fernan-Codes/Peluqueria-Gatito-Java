public class mascota {
    // Atributos privados
    private String nombre;
    private String raza;
    private String servicio;
    private double costo;
    private dueñoDeMascota dueño; 

    public mascota(String nombre, String raza, String servicio, double costo, dueñoDeMascota dueño) {
        this.nombre = nombre;
        this.raza = raza;
        this.servicio = servicio;
        this.costo = costo;
        this.dueño = dueño;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    public dueñoDeMascota getDueño() { return dueño; }
    public void setDueño(dueñoDeMascota dueño) { this.dueño = dueño; }

    // Método para el Ticket
    @Override
    public String toString() {
        return "Nombre de la mascota: " + nombre +
               "\nRaza: " + raza +
               "\nServicio: " + servicio +
               "\nCosto: $" + costo +
               "\n------------------------------------------\n" + 
               dueño.toString(); // Usa el toString de la clase dueñoDeMascota para mostrar la información del dueño
    }
}