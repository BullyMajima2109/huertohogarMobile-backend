package cl.huerto.huertohogar.auth;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder; 

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder; 

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrarUsuario(Usuario nuevoUsuario) {
     
        if (usuarioRepository.existsByEmail(nuevoUsuario.getEmail())) {
            throw new RuntimeException("El email ya está en uso.");
        }

    
        String hashedPassword = passwordEncoder.encode(nuevoUsuario.getPassword());
        nuevoUsuario.setPassword(hashedPassword);

        return usuarioRepository.save(nuevoUsuario);
    }
    

    public Usuario loginUsuario(String email, String password) {
        Usuario usuario = usuarioRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));


        if (passwordEncoder.matches(password, usuario.getPassword())) {
            return usuario; 
        } else {
            throw new RuntimeException("Contraseña incorrecta.");
        }
    }
}