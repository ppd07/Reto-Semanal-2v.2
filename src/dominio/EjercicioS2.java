package dominio;

package dominio;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class EjercicioS2 { 

        List<LecturaSensor> lecturas = List.of(//El toString que hice en LecturaSensor
                new LecturaSensor("1", 20.5, "temperatura", LocalDateTime.now().minusHours(2)),
                new LecturaSensor("2", 30.1, "humedad", LocalDateTime.now().minusHours(10)),
                new LecturaSensor("3", 22.0, "temperatura", LocalDateTime.now().minusHours(1)),
                new LecturaSensor("4", 18.7, "temperatura", LocalDateTime.now().minusHours(30))
        );

        // 1. Filtrar por tipo
        var filtradas = lecturas.stream()
                .filter(l -> l.getTipo().equals("temperatura"))
                .toList();

        System.out.println("Lecturas filtradas:");
        filtradas.forEach(System.out::println);

        // 2. Promedio últimas 24h
        LocalDateTime limite = LocalDateTime.now().minusHours(24);

        double promedio = lecturas.stream()
                .filter(l -> l.getTimestamp().isAfter(limite))
                .mapToDouble(l -> l.getValor())
                .average()
                .orElse(0);

        System.out.println("\nPromedio últimas 24h: " + promedio);

        // 3. Valor máximo
        var max = lecturas.stream()
                .max(Comparator.comparingDouble(l -> l.getValor()))
                .orElse(null);

        System.out.println("\nLectura con valor máximo:");
        System.out.println(max);
    }
}

