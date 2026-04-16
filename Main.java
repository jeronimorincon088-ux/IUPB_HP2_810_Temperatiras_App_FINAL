import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (Scanner sc = new Scanner(System.in)) {
            ServicioTemperaturas servicio = new ServicioTemperaturas("temperaturas.csv");

            System.out.print("Fecha inicio (dd/MM/yyyy): ");
            LocalDate inicio = LocalDate.parse(sc.nextLine(), formato);

            System.out.print("Fecha fin (dd/MM/yyyy): ");
            LocalDate fin = LocalDate.parse(sc.nextLine(), formato);

            Map<String, Double> promedios = servicio.promedioPorCiudadEnRango(inicio, fin);

            System.out.println("\nPromedios:");
            promedios.forEach((c, p) -> System.out.println(c + ": " + p));

            System.out.print("\nFecha consulta (dd/MM/yyyy): ");
            LocalDate fecha = LocalDate.parse(sc.nextLine(), formato);

            Optional<RegistroTemperatura> max = servicio.ciudadMasCalurosa(fecha);
            Optional<RegistroTemperatura> min = servicio.ciudadMasFria(fecha);

            if (max.isPresent() && min.isPresent()) {
                System.out.println("Más calurosa: " + max.get().getCiudad() +
                        " (" + max.get().getTemperatura() + " °C)");
                System.out.println("Más fría: " + min.get().getCiudad() +
                        " (" + min.get().getTemperatura() + " °C)");
            } else {
                System.out.println("Sin datos para esa fecha.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
