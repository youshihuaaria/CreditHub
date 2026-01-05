package me.aria.credit.user_service.strategy.user.enable.Impl;

import lombok.RequiredArgsConstructor;
import me.aria.credit.user_service.dto.request.UserEnableRequest;
import me.aria.credit.user_service.entity.User;
import me.aria.credit.user_service.mapper.UserMapper;
import me.aria.credit.user_service.strategy.user.enable.UserEnableStrategy;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserEnableStrategyImpl implements UserEnableStrategy {
    private final UserMapper userMapper;

    @Override
    public boolean supports(Object request) {
        return request instanceof UserEnableRequest;
    }

    @Override
    public void enable(Object request, User user) {
        userMapper.updateUserFromUserEnableRequest((UserEnableRequest) request, user);
    }
}
