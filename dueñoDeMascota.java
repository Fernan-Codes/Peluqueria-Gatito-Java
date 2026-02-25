public class dueñoDeMascota{

    private String nombre;
    private String celular;

    public dueñoDeMascota(String nombre, String celular) {
        this.nombre = nombre;
        this.celular = celular;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    @Override 
        public String toString() {
        return "Dueño: " + nombre + "\nCelular: " + celular;
    }
}

