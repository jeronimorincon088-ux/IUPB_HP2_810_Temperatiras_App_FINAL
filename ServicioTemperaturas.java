import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ServicioTemperaturas {

    private List<RegistroTemperatura> registros;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ServicioTemperaturas(String rutaArchivo) throws IOException {
        registros = Files.lines(Paths.get(rutaArchivo))
                .skip(1)
                .map(linea -> linea.split(","))
                .map(p -> new RegistroTemperatura(
                        p[0],
                        LocalDate.parse(p[1], FORMATO),
                        Double.parseDouble(p[2])
                ))
                .collect(Collectors.toList());
    }

    public Map<String, Double> promedioPorCiudadEnRango(LocalDate inicio, LocalDate fin) {
        return registros.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(
                        RegistroTemperatura::getCiudad,
                        Collectors.averagingDouble(RegistroTemperatura::getTemperatura)
                ));
    }

    public Optional<RegistroTemperatura> ciudadMasCalurosa(LocalDate fecha) {
        return registros.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .max(Comparator.comparingDouble(RegistroTemperatura::getTemperatura));
    }

    public Optional<RegistroTemperatura> ciudadMasFria(LocalDate fecha) {
        return registros.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .min(Comparator.comparingDouble(RegistroTemperatura::getTemperatura));
    }
}
