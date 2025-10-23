package pe.edu.uni.demospring.service;

import pe.edu.uni.demospring.model.Contrato;
import pe.edu.uni.demospring.model.Servicio;
import pe.edu.uni.demospring.model.Usuario;
import pe.edu.uni.demospring.repository.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratoService {

    private final ContratoRepository contratoRepository;

    @Autowired
    public ContratoService(ContratoRepository contratoRepository) {
        this.contratoRepository = contratoRepository;
    }

    /**
     * Guarda un contrato individual
     */
    public Contrato guardarContrato(Contrato contrato) {
        return contratoRepository.save(contrato);
    }

    /**
     * Obtiene todos los contratos (para administrador)
     */
    public List<Contrato> obtenerTodos() {
        return contratoRepository.findAll();
    }

    /**
     * Guarda múltiples contratos desde la sesión del usuario
     * Se llama cuando el usuario procesa el pago
     */
    public void guardarContratosDesdeSesion(Usuario usuario, List<Servicio> servicios,
                                            String telefono, String fecha, String lugar, String comentarios) {
        if (usuario == null || servicios == null || servicios.isEmpty()) {
            return;
        }

        for (Servicio servicio : servicios) {
            Contrato contrato = new Contrato();
            contrato.setUsuario(usuario);
            contrato.setNombre(usuario.getNombre());
            contrato.setEmail(usuario.getEmail());
            contrato.setTelefono(telefono);
            contrato.setFecha(fecha);
            contrato.setLugar(lugar);
            contrato.setNombreServicio(servicio.getNombre());
            contrato.setEvento(servicio.getDescripcion());
            contrato.setPrecio(servicio.getPrecio());
            contrato.setComentarios(comentarios);

            contratoRepository.save(contrato);
        }
    }

    /**
     * Obtiene los contratos de un usuario específico
     */
    public List<Contrato> obtenerPorUsuario(Usuario usuario) {
        return contratoRepository.findByUsuario(usuario);
    }

    /**
     * Guarda un contrato simple
     */
    public void guardar(Contrato contrato) {
        contratoRepository.save(contrato);
    }
}