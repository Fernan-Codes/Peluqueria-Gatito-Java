public class peluqueria {
    // atributos privados 
    private int costoUñas = 110;
    private int costoCortePelo = 150;
    private int costoBaño = 200;

    // Constructor 
    public peluqueria(int costoUñas, int costocortepelo, int costobaño) {
        this.costoBaño = costobaño;
        this.costoCortePelo = costocortepelo;
        this.costoUñas = costoUñas;
    }

    // Getters 
    public int getCostoUñas() { return costoUñas; }
    public int getCostoCortePelo() { return costoCortePelo; }
    public int getCostoBaño() { return costoBaño; }

    // Servicio completo
    public int getServicioCompleto() {
        return costoUñas + costoBaño + costoCortePelo;
    }
}