package me.aria.credit.user_service.strategy.user.enable;

import me.aria.credit.user_service.entity.User;

public interface UserEnableStrategy {
    boolean supports(Object request);

    void enable(Object request, User user);
}