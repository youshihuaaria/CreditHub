package me.aria.credit.user_service.strategy.user.enable.Impl;

import lombok.RequiredArgsConstructor;
import me.aria.credit.user_service.dto.request.UserRequest;
import me.aria.credit.user_service.dto.request.UserRequestGoogle;
import me.aria.credit.user_service.entity.User;
import me.aria.credit.user_service.mapper.UserMapper;
import me.aria.credit.user_service.repository.UserRepository;
import me.aria.credit.user_service.strategy.user.enable.UserEnableStrategy;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GoogleEnableStrategyImpl implements UserEnableStrategy {
    private final UserMapper userMapper;

    @Override
    public boolean supports(Object request) {
        return request instanceof UserRequestGoogle;
    }

    @Override
    public void enable(Object request, User user) {
        userMapper.updateUserFromGoogleRequest((UserRequestGoogle) request, user);
    }
}
