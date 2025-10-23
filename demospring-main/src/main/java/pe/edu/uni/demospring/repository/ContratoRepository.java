package pe.edu.uni.demospring.repository;

import pe.edu.uni.demospring.model.Contrato;
import pe.edu.uni.demospring.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {
    List<Contrato> findByUsuario(Usuario usuario);
}