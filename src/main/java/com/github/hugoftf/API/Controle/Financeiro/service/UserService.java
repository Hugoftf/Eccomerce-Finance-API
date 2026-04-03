package com.github.hugoftf.API.Controle.Financeiro.service;

import com.github.hugoftf.API.Controle.Financeiro.dto.UserDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.UserResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.BusinessException;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.NotFoundException;
import com.github.hugoftf.API.Controle.Financeiro.model.Role;
import com.github.hugoftf.API.Controle.Financeiro.model.User;
import com.github.hugoftf.API.Controle.Financeiro.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO register(UserDTO dto){

        validate(dto);

        if (userRepository.existsByEmail(dto.email())) {
            throw new BusinessException("Email já cadastrado");
        }

        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(Role.ADMIN);

        User saved = userRepository.save(user);



        return mapToResponse(saved);
    }

    private void validate(UserDTO dto) {
        if (dto.name() == null || dto.name().isBlank()) {
            throw new BusinessException("Nome é obrigatório");
        }

        if (dto.email() == null || dto.email().isBlank()) {
            throw new BusinessException("Email é obrigatório");
        }

        if (dto.password() == null || dto.password().length() < 6) {
            throw new BusinessException("Senha deve ter pelo menos 6 caracteres");
        }
    }

    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getRole().name()
        );
    }

    public User findByEmail(String email) {

        Optional<User> byEmail = userRepository.findByEmail(email);
        if (byEmail.isEmpty()){
            throw new NotFoundException("Usuario não encontrado");
        }
        return byEmail.get();
    }
}
