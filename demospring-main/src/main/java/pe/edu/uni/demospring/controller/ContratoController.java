package pe.edu.uni.demospring.controller;

import pe.edu.uni.demospring.service.ContratoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class ContratoController {

    private final ContratoService contratoService;

    @Autowired
    public ContratoController(ContratoService contratoService) {
        this.contratoService = contratoService;
    }

    // NOTA: Los métodos /guardarContrato y @ModelAttribute fueron ELIMINADOS,
    // ya que la lógica de contratación se movió a SesionController.

    @GetMapping("/verContratos")
    public String verContratos(Model model, HttpSession session) {
        if (session.getAttribute("adminLogueado") == null) {
            return "redirect:/login";
        }

        // Obtiene la lista completa de contratos desde la base de datos
        model.addAttribute("contratos", contratoService.obtenerTodos());
        return "lista-contratos";
    }
}

