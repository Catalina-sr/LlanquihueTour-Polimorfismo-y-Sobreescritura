package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;
import java.util.List;
import java.util.ArrayList;

public class GestorServicios {

    private final List<ServicioTuristico> listaServicios = new ArrayList<>();
    public List<ServicioTuristico> crearServicios(){

        listaServicios.clear();

        RutaGastronomica ruta1 = new RutaGastronomica("Ruta del Kuchen y Café de grano", 35000, 3.5,5);
        RutaGastronomica ruta2 = new RutaGastronomica("Del Campo a la Mesa", 28990, 4, 4);

        listaServicios.add(ruta1);
        listaServicios.add(ruta2);

        PaseoLacustre paseo1 = new PaseoLacustre("Travesía a los Volcanes", 20000, 2.5, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación por la Bahía de Puerto Varas", 15000, 1, "Lancha");

        listaServicios.add(paseo1);
        listaServicios.add(paseo2);

        ExcursionCultural ex1 = new ExcursionCultural("Cultura y Tradiciones del Sur", 18000,2.5, "Llanquihue");
        ExcursionCultural ex2 = new ExcursionCultural("Historia y Arquitectura de Frutillar", 22000, 3, "Frutillar");

        listaServicios.add(ex1);
        listaServicios.add(ex2);

        return listaServicios;
    }

}
