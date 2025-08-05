package mx.edu.utez.despliegue.modules.auth;

import mx.edu.utez.despliegue.modules.auth.dto.LoginRequestDTO;
import mx.edu.utez.despliegue.modules.user.BeanUser;
import mx.edu.utez.despliegue.modules.user.UserRepository;
import mx.edu.utez.despliegue.security.jwt.JWTUtils;
import mx.edu.utez.despliegue.security.jwt.UDService;
import mx.edu.utez.despliegue.utils.APIResponse;
import mx.edu.utez.despliegue.utils.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UDService udService;

    @Autowired
    private JWTUtils jwtUtils;

    @Transactional(readOnly = true)
    public APIResponse doLogin(LoginRequestDTO payload) {

        try {
            BeanUser found = userRepository.findByUsername(payload.getUsername()).orElse(null);
            if (found == null) {
                return new APIResponse(
                        "Usuario o contraseña incorrectos",
                        true,
                        HttpStatus.NOT_FOUND
                );
            }

            if (!PasswordEncoder.verifyPassword(payload.getPassword(), found.getPassword())) {
                return new APIResponse(
                        "Las contraseñas no coinciden",
                        true,
                        HttpStatus.BAD_REQUEST
                );
            }

            UserDetails ud = udService.loadUserByUsername(found.getUsername());
            String token = jwtUtils.generateToken(ud);
            return new APIResponse(
                    "Inicio de sesi��n exitoso",
                    token,
                    false,
                    HttpStatus.OK
            );

        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse(
                    "Error al iniciar sesion",
                    true,
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse register(BeanUser payload) {
        try {
            BeanUser found = userRepository.findByUsername(payload.getUsername()).orElse(null);
            if (found != null) {
                return new APIResponse(
                        "El usuario ya existe",
                        true,
                        HttpStatus.BAD_REQUEST
                );
            }

            payload.setPassword(PasswordEncoder.encodePassword(payload.getPassword()));
            userRepository.save(payload);

            return new APIResponse(
                    "Usuario registrado exitosamente",
                    false,
                    HttpStatus.CREATED
            );

        } catch (Exception ex) {
            ex.printStackTrace();
            return new APIResponse(
                    "Error al registrar el usuario",
                    true,
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
