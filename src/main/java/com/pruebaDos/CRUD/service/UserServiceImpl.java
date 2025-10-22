package com.pruebaDos.CRUD.service;

import com.pruebaDos.CRUD.config.JwtUtil;
import com.pruebaDos.CRUD.dto.*;
import com.pruebaDos.CRUD.exception.DuplicateEmailException;
import com.pruebaDos.CRUD.exception.InvalidCredentialsException;
import com.pruebaDos.CRUD.exception.UserNotFoundException;
import com.pruebaDos.CRUD.mapper.UserMapper;
import com.pruebaDos.CRUD.model.UserModel;
import com.pruebaDos.CRUD.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public UserUpdateResponseDTO update(UserUpdateRequestDTO user) {
        UserModel existingUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new UserNotFoundException(user.getId()));
        existingUser.setEmail(user.getEmail());
        existingUser.setUsername(user.getUsername());
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        UserModel updatedUser = userRepository.save(existingUser);
        return userMapper.mapToUpdateDTO(updatedUser);
    }

    @Override
    public UserProfileResponseDTO getProfile(Long id) {
        UserModel user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return userMapper.mapToProfileDTO(user);
    }

    @Override
    @Transactional
    public UserDeleteResponseDTO delete(Long id) {
        UserModel user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        userRepository.delete(user);
        return new UserDeleteResponseDTO(id, "Usuario eliminado correctamente");
    }

    @Override
    public UserLoginResponseDTO login(UserLoginRequestDTO user) {
        UserModel userModel = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserNotFoundException(user.getEmail()));

        if (!passwordEncoder.matches(user.getPassword(), userModel.getPassword())) {
            throw new InvalidCredentialsException("Contraseña incorrecta");
        }

        // Generar token JWT
        String token = jwtUtil.generateToken(userModel.getEmail());

        // Crear respuesta con username y token
        UserLoginResponseDTO response = new UserLoginResponseDTO();
        response.setUsername(userModel.getUsername());
        response.setToken(token);

        return response;
    }

    @Override
    public UserRegisterResponseDTO create(UserRegisterRequestDTO user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateEmailException(user.getEmail());
        }
        UserModel userModel = userMapper.mapToRegisterModel(user);
        userModel.setPassword(passwordEncoder.encode(user.getPassword()));
        UserModel userCreated = userRepository.save(userModel);
        UserRegisterResponseDTO userRegisterResponseDTO = userMapper.mapToRegisterDTO(userCreated);
        return userRegisterResponseDTO;
    }

}
