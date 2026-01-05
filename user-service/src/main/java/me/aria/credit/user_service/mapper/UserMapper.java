package me.aria.credit.user_service.mapper;

import me.aria.credit.user_service.dto.request.UserEnableRequest;
import me.aria.credit.user_service.dto.request.UserRequest;
import me.aria.credit.user_service.dto.request.UserRequestGoogle;
import me.aria.credit.user_service.dto.response.UserEnabledResponse;
import me.aria.credit.user_service.dto.response.UserResponse;
import me.aria.credit.user_service.entity.Role;
import me.aria.credit.user_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserRequest userRequest);

    UserRequest toUserRequest(User user);

    UserResponse toUserResponse(User user);

    UserEnabledResponse toUserEnabledResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    void updateUserFromGoogleRequest(UserRequestGoogle request, @MappingTarget User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "phoneNumber", ignore = true)
    @Mapping(target = "name", ignore = true)
    void updateUserFromUserEnableRequest(UserEnableRequest request, @MappingTarget User user);
}
