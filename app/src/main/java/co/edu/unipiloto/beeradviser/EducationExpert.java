package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;
public class EducationExpert {
    /**
     * Devuelve los servicios disponibles según la categoría
     * seleccionada por el usuario.
     *
     * @param category Categoría elegida en el Spinner
     * @return Lista de servicios educativos
     */
    public List<String> getServices(String category){

        List<String> services = new ArrayList<>();

        switch (category) {
            case "Foro":
                services.add("Foro técnico");
                services.add("Foro social");
                services.add("Aclaración de dudas");
                break;
            case "Tutorías":
                services.add("Tutoría individual");
                services.add("Tutoría grupal");
                services.add("Asesoría con docente");
                services.add("Monitorias académicas");
                break;
            case "Biblioteca":
                services.add("Libros digitales");
                services.add("Bases de datos");
                services.add("Repositorio institucional");
                break;
            case "Recursos multimedia":
                services.add("Videos");
                services.add("Podcasts");
                services.add("Infogradias");
                break;
            default:
                services.add("Cuestionarios");
                services.add("Entrega de tareas");
                services.add("Retroalimentación");
                break;
        }

        return services;
    }

}