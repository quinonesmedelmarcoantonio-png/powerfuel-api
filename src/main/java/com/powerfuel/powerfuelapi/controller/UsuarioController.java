package com.powerfuel.powerfuelapi.controller;

import com.powerfuel.powerfuelapi.model.Usuario;
import com.powerfuel.powerfuelapi.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. Listar todos los usuarios
    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    // 2. Obtener un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Crear usuario (Ruta original)
    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // 4. REGISTRAR un usuario (Nuevo para el Login)
    //@PostMapping("/registro")
    //public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        //if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
           // return ResponseEntity.badRequest().body("El correo ya está registrado");
        //}
        //return ResponseEntity.ok(usuarioRepository.save(usuario));
    //}

        // 4. REGISTRAR un usuario (Nuevo para el Login)
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
            return ResponseEntity.badRequest().body("El correo ya está registrado");
        }
        
        // ESTA LÍNEA HACE LA MAGIA: Si no mandan fecha, le pone la de hoy
        if (usuario.getFecha_alta() == null) {
            usuario.setFecha_alta(java.time.LocalDate.now());
        }
        
        return ResponseEntity.ok(usuarioRepository.save(usuario));
    }



    // 5. INICIAR SESIÓN (Nuevo para el Login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario datos) {
        return usuarioRepository.findByCorreo(datos.getCorreo())
                .filter(u -> u.getContrasena_hash().equals(datos.getContrasena_hash()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build());
    }

    // 6. Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario datos) {
        return usuarioRepository.findById(id)
                .map(usuario -> {
                    usuario.setNombre_completo(datos.getNombre_completo());
                    usuario.setCorreo(datos.getCorreo());
                    usuario.setTelefono(datos.getTelefono());
                    usuario.setRol(datos.getRol());
                    usuario.setContrasena_hash(datos.getContrasena_hash());
                    usuario.setFecha_alta(datos.getFecha_alta());
                    return ResponseEntity.ok(usuarioRepository.save(usuario));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 7. ELIMINAR usuario (Para el botón de Eliminar Cuenta)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
