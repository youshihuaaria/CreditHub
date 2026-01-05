package me.aria.credit.user_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class UserResponse {
    private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    private String password;
}
