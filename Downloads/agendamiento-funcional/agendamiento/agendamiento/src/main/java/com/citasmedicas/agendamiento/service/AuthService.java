package com.citasmedicas.agendamiento.service;

import com.citasmedicas.agendamiento.dto.AuthDTO;
import com.citasmedicas.agendamiento.entity.Usuario;
import com.citasmedicas.agendamiento.entity.Paciente;
import com.citasmedicas.agendamiento.repository.PacienteRepository;
import com.citasmedicas.agendamiento.repository.UsuarioRepository;
import com.citasmedicas.agendamiento.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthDTO.AuthResponse login(AuthDTO.LoginRequest request) {
        log.info("🔍 Intentando login para: {}", request.getCorreo());

        try {
            // 1. Verificar manualmente primero para debug
            Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                    .orElseThrow(() -> {
                        log.error("❌ Usuario no encontrado: {}", request.getCorreo());
                        return new RuntimeException("Usuario no encontrado");
                    });

            log.info("✅ Usuario encontrado: {}", usuario.getCorreo());
            log.info("📊 Rol del usuario: {}", usuario.getRol());
            log.info("🔑 Password en BD: {}", usuario.getPassword());

            // 2. Verificar password manualmente para debug
            boolean passwordMatches = passwordEncoder.matches(request.getPassword(), usuario.getPassword());
            log.info("🔍 Coincidencia de password: {}", passwordMatches);

            // AÑADIR DEBUG EXTRA
            log.info("🔍 Password ingresado (raw): {}", request.getPassword());
            log.info("🔍 Password en BD (encoded): {}", usuario.getPassword());

            // Verificar si el password está vacío o null
            if (usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
                log.error("❌ Password en BD está vacío o null");
                throw new RuntimeException("Credenciales inválidas");
            }

            if (!passwordMatches) {
                log.error("❌ Password NO coincide para: {}", request.getCorreo());
                throw new RuntimeException("Credenciales inválidas");
            }

            log.info("✅ Password válido");

            // 3. Autenticar con Spring Security
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getCorreo(),
                            request.getPassword()
                    )
            );

            // 4. Generar token
            String token = jwtService.generateToken(usuario);
            log.info("✅ Token generado exitosamente");

            // 5. Crear respuesta
            AuthDTO.AuthResponse response = AuthDTO.AuthResponse.fromTokenAndUsuario(token, usuario);

            // 6. Si es paciente, usar id_paciente para citas
            if (usuario.getPaciente() != null) {
                response.getUsuario().setId(usuario.getPaciente().getIdPaciente());
                log.info("👤 Usuario es PACIENTE, ID paciente: {}", usuario.getPaciente().getIdPaciente());
            } else if (usuario.getMedico() != null) {
                log.info("👨‍⚕️ Usuario es MÉDICO");
            } else {
                log.info("👑 Usuario es ADMINISTRADOR");
            }

            return response;

        } catch (Exception e) {
            log.error("💥 Error en login: {}", e.getMessage(), e);
            throw new RuntimeException("Error en autenticación: " + e.getMessage());
        }
    }

    @Transactional
    public AuthDTO.AuthResponse registerPaciente(AuthDTO.RegisterRequest request) {
        log.info("📝 Registrando nuevo paciente: {}", request.getCorreo());

        try {
            // 1. Registrar usuario
            Usuario usuario = usuarioService.registrarUsuario(request);
            log.info("✅ Usuario registrado: {}", usuario.getCorreo());

            // 2. Crear perfil de Paciente
            Paciente paciente = Paciente.builder()
                    .usuario(usuario)
                    .fechaNacimiento(LocalDate.now().minusYears(18))
                    .genero(Paciente.Genero.OTRO)
                    .tipoSangre("No especificado")
                    .alergias("Ninguna")
                    .antecedentes("Ninguno")
                    .build();

            Paciente pacienteGuardado = pacienteRepository.save(paciente);
            log.info("✅ Paciente creado con ID: {}", pacienteGuardado.getIdPaciente());

            // 3. Generar token
            String token = jwtService.generateToken(usuario);

            // 4. Crear respuesta usando ID del PACIENTE
            AuthDTO.AuthResponse response = AuthDTO.AuthResponse.fromTokenAndUsuario(token, usuario);
            response.getUsuario().setId(pacienteGuardado.getIdPaciente());

            return response;

        } catch (Exception e) {
            log.error("💥 Error registrando paciente: {}", e.getMessage(), e);
            throw new RuntimeException("Error al registrar paciente: " + e.getMessage());
        }
    }

    @Transactional
    public AuthDTO.AuthResponse registerMedico(AuthDTO.RegisterRequest request) {
        log.info("📝 Registrando nuevo médico: {}", request.getCorreo());

        try {
            Usuario usuario = usuarioService.registrarMedico(request);
            log.info("✅ Médico registrado: {}", usuario.getCorreo());

            String token = jwtService.generateToken(usuario);
            return AuthDTO.AuthResponse.fromTokenAndUsuario(token, usuario);

        } catch (Exception e) {
            log.error("💥 Error registrando médico: {}", e.getMessage(), e);
            throw new RuntimeException("Error al registrar médico: " + e.getMessage());
        }
    }
}