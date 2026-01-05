package me.aria.credit.user_service.service;

import lombok.RequiredArgsConstructor;
import me.aria.credit.user_service.dto.request.UserEnableRequest;
import me.aria.credit.user_service.dto.request.UserRequest;
import me.aria.credit.user_service.dto.request.UserRequestGoogle;
import me.aria.credit.user_service.dto.response.UserEnabledResponse;
import me.aria.credit.user_service.dto.response.UserResponse;
import me.aria.credit.user_service.entity.User;
import me.aria.credit.user_service.mapper.UserMapper;
import me.aria.credit.user_service.repository.UserRepository;
import me.aria.credit.user_service.strategy.user.enable.UserEnableStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    private final List<UserEnableStrategy> strategyList;

    private final UserMapper userMapper;

    public UserResponse save(UserRequest userRequest) {
        User user = userMapper.toUser(userRequest);
        User savedUser = userRepository.save(user);
        return userMapper.toUserResponse(savedUser);
    }

    public UserEnabledResponse enableUser(UserEnableRequest  request, Long id) throws Exception {
        return enableUserInternal(request, id);
    }

    public UserEnabledResponse enableUserFromGoogle (UserRequestGoogle request, Long id) throws Exception {
        return enableUserInternal(request, id);
    }

    private UserEnabledResponse enableUserInternal (Object request, Long id) throws Exception {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new Exception("User not found"));

        UserEnableStrategy strategy = strategyList.stream().filter(s -> s.supports(request)).findFirst().orElseThrow(() -> new Exception("Strategy not found:" + request));

        strategy.enable(request, user);

        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return userMapper.toUserEnabledResponse(savedUser);
    }

}
