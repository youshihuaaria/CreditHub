package me.aria.credit.user_service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import me.aria.credit.user_service.validation.SSN;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    private String name;

    private String email;

    private String phoneNumber;

    @SSN
    private String SSN;

    private String password;
}
