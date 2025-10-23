package pe.edu.uni.demospring.service;

import pe.edu.uni.demospring.model.Usuario;
import pe.edu.uni.demospring.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Registra un nuevo usuario en la base de datos.
     * NOTA: En un proyecto real, la contraseña DEBE ser hasheada aquí.
     * @param usuario El objeto Usuario a registrar.
     * @return El Usuario guardado.
     */
    public Usuario registrarUsuario(Usuario usuario) {
        // Lógica de negocio (ej. validar datos, hashear contraseña)
        return usuarioRepository.save(usuario);
    }

    /**
     * Busca un usuario por su email para el proceso de inicio de sesión.
     * @param email Correo del usuario.
     * @return Optional que puede contener el Usuario.
     */
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    /**
     * Verifica si un email ya está registrado.
     * @param email Correo a verificar.
     * @return true si ya existe, false si está disponible.
     */
    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmailIgnoreCase(email);
    }
    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}
