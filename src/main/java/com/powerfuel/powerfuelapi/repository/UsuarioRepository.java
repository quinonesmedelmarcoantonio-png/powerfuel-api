package com.powerfuel.powerfuelapi.repository;

import com.powerfuel.powerfuelapi.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // <-- Importante para el Optional

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // ESTA ES LA LÍNEA QUE FALTA
    Optional<Usuario> findByCorreo(String correo);
    
}