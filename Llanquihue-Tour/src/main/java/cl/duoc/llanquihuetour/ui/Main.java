package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.model.ServicioTuristico;


import java.util.List;

public class Main {

    public static void main(String[] args) {

        GestorServicios gestor = new GestorServicios();
        List<ServicioTuristico> servicios = gestor.crearServicios();

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();

        }

    }

}