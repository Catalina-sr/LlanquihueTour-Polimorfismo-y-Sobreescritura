package cl.duoc.llanquihuetour.model;

import java.text.NumberFormat;
import java.util.Locale;

public class ServicioTuristico {

    private String nombre;
    private int precio;
    private double duracionHoras;

    public ServicioTuristico(String nombre, int precio, double duracionHoras) {
        setNombre(nombre);
        setPrecio(precio);
        setDuracionHoras(duracionHoras);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El campo nombre no puede estar vacío.");
        }

        this.nombre = nombre.trim();
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero.");
        }

        this.precio = precio;

    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        if (duracionHoras <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero.");
        }

        this.duracionHoras = duracionHoras;
    }

    public String getTipoTour() {
        return "Servicio Turístico";
    }

    public void mostrarInformacion(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "\n✦════════ SERVICIO TURÍSTICO ════════✦ " +
                "\nTipo de Tour: " + getTipoTour() +
                "\nNombre: " + nombre +
                "\nPrecio : " + NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).format(precio) +
                "\nDuración de horas: " + duracionHoras;
    }
}

