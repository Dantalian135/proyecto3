package pe.edu.uni.demospring.controller;

import pe.edu.uni.demospring.model.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/sesion")
public class SesionController {

    // Lista de servicios disponibles (simulando datos de la DB)
    private static final Map<Long, Servicio> serviciosDisponibles = Map.of(
            1L, new Servicio(1L, "Video y Fotografía de Eventos", "Cobertura completa de bodas, bautizos, etc.", 500.00),
            2L, new Servicio(2L, "Producción de Video", "Creación de contenido audiovisual corporativo y publicitario.", 800.00),
            3L, new Servicio(3L, "Video y Fotografía con Drones", "Tomas aéreas impresionantes para eventos y propiedades.", 650.00)
    );

    @GetMapping
    public String mostrarSesion(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/perfil";
        }

        // --- Lógica del Carrito ---
        @SuppressWarnings("unchecked")
        List<Servicio> carrito = (List<Servicio>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }

        double totalPagar = carrito.stream().mapToDouble(Servicio::getPrecio).sum();

        model.addAttribute("nombreUsuario", session.getAttribute("nombreUsuario"));
        model.addAttribute("emailUsuario", session.getAttribute("emailUsuario"));
        model.addAttribute("servicios", carrito);
        model.addAttribute("totalPagar", String.format("%.2f", totalPagar));
        // --------------------------

        return "sesion";
    }

    @PostMapping("/agregar-servicio")
    public String agregarServicio(@RequestParam("servicioId") Long servicioId, HttpSession session, RedirectAttributes ra) {
        if (session.getAttribute("usuarioLogueado") == null) {
            // Requiere iniciar sesión antes de agregar al carrito
            ra.addFlashAttribute("error", "Necesitas iniciar sesión para contratar servicios.");
            return "redirect:/perfil";
        }

        Servicio servicio = serviciosDisponibles.get(servicioId);
        if (servicio != null) {
            @SuppressWarnings("unchecked")
            List<Servicio> carrito = (List<Servicio>) session.getAttribute("carrito");
            if (carrito == null) {
                carrito = new ArrayList<>();
            }
            carrito.add(servicio);
            session.setAttribute("carrito", carrito);
            ra.addFlashAttribute("mensaje", "Servicio '" + servicio.getNombre() + "' añadido al carrito.");
        }

        // Redirigir a servicios para que pueda agregar más
        return "redirect:/servicios";
    }

    @PostMapping("/eliminar-servicio")
    public String eliminarServicio(@RequestParam("servicioIndex") int servicioIndex, HttpSession session, RedirectAttributes ra) {
        @SuppressWarnings("unchecked")
        List<Servicio> carrito = (List<Servicio>) session.getAttribute("carrito");

        if (carrito != null && servicioIndex >= 0 && servicioIndex < carrito.size()) {
            String nombreServicio = carrito.remove(servicioIndex).getNombre();
            session.setAttribute("carrito", carrito);
            ra.addFlashAttribute("mensaje", "Servicio '" + nombreServicio + "' eliminado del carrito.");
        }

        return "redirect:/sesion";
    }

    @PostMapping("/procesar-pago")
    public String procesarPago(HttpSession session, RedirectAttributes ra) {
        // En una aplicación real, aquí se procesaría la pasarela de pago y se crearía el registro final del contrato en la DB.

        @SuppressWarnings("unchecked")
        List<Servicio> carrito = (List<Servicio>) session.getAttribute("carrito");

        if (carrito != null && !carrito.isEmpty()) {
            String totalPagar = String.format("%.2f", carrito.stream().mapToDouble(Servicio::getPrecio).sum());

            // Simulación de creación de un Contrato real en la DB con los servicios del carrito
            // **Pendiente:** Integrar aquí la lógica de guardar el Contrato/Orden en la DB.

            // Limpia el carrito después de la simulación de pago
            session.removeAttribute("carrito");
            ra.addFlashAttribute("mensaje", "¡Pago procesado con éxito! Total: S/ " + totalPagar + ". Gracias por tu reserva.");
        } else {
            ra.addFlashAttribute("error", "El carrito está vacío. No hay nada que pagar.");
        }

        return "redirect:/sesion";
    }

    // Métodos de descarga de reportes (simulados)
    @GetMapping("/descargar-reporte")
    public String descargarReporte(RedirectAttributes ra) {
        ra.addFlashAttribute("mensaje", "Reporte PDF en generación (simulación)...");
        return "redirect:/sesion";
    }

    @GetMapping("/descargar-reporte-excel")
    public String descargarReporteExcel(RedirectAttributes ra) {
        ra.addFlashAttribute("mensaje", "Reporte Excel en generación (simulación)...");
        return "redirect:/sesion";
    }
}
