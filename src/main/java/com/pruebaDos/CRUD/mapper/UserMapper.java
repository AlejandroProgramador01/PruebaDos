package com.pruebaDos.CRUD.mapper;

import com.pruebaDos.CRUD.dto.*;
import com.pruebaDos.CRUD.model.UserModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserModel mapToRegisterModel(UserRegisterRequestDTO dto);
    UserRegisterResponseDTO mapToRegisterDTO(UserModel model);
    UserProfileResponseDTO mapToProfileDTO(UserModel model);
    UserUpdateResponseDTO mapToUpdateDTO(UserModel model);
    UserLoginResponseDTO mapToLoginDTO(UserModel model);
}
