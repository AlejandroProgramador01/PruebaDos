package com.pruebaDos.CRUD.service;

import com.pruebaDos.CRUD.dto.*;

public interface UserService {
    UserRegisterResponseDTO create(UserRegisterRequestDTO user);
    UserLoginResponseDTO login(UserLoginRequestDTO user);
    UserUpdateResponseDTO update(UserUpdateRequestDTO user);
    UserProfileResponseDTO getProfile(Long id);
    UserDeleteResponseDTO delete(Long id);
}
