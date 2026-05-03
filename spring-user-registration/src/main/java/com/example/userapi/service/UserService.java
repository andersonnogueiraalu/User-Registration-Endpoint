package com.example.userapi.service;

import com.example.userapi.dto.CadastroRequest;
import com.example.userapi.dto.CadastroResponse;
import com.example.userapi.model.User;
import com.example.userapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public CadastroResponse cadastrar(CadastroRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado: " + request.getEmail());
        }

        User user = new User();
        user.setNome(request.getNome());
        user.setEmail(request.getEmail());
        user.setSenha(passwordEncoder.encode(request.getSenha()));

        User salvo = userRepository.save(user);

        return new CadastroResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail(),
                salvo.getCriadoEm()
        );
    }
}
