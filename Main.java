
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        // ── 1. Cargar estructura y tablas desde archivos ──────────
        // Asegúrate de que los archivos estén en el directorio de trabajo
        // o ajusta las rutas absolutas.
        RedBayesiana red = LectorArchivos.cargarEstructura("estructura.txt");
        LectorArchivos.cargarTablas("tablas.txt", red);

        // ── 2. Mostrar estructura y tablas ────────────────────────
        red.imprimirEstructura();
        red.imprimirTablas();

        // ── 3. Inferencia: P(Appointment | Rain=light, Maintenance=no) ──
        MotorInferencia motor = new MotorInferencia(red);
        Map<String, String> evidencia = new LinkedHashMap<>();
        evidencia.put("Rain", "light");
        evidencia.put("Maintenance", "no");

        Map<String, Double> resultado = motor.inferir("Appointment", evidencia);

        // ── 4. Resultado final ────────────────────────────────────
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         RESULTADO FINAL              ║");
        System.out.println("╠══════════════════════════════════════╣");
        for (Map.Entry<String, Double> e : resultado.entrySet()) {
            System.out.printf("║  P(Appointment=%-8s | e) = %.4f  ║%n",
                    e.getKey(), e.getValue());
        }
        System.out.println("╚══════════════════════════════════════╝");
    }
}