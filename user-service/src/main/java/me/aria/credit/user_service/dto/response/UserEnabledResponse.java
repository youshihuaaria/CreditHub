package me.aria.credit.user_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import me.aria.credit.user_service.validation.SSN;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEnabledResponse {
    private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    @SSN
    private String SSN;

    private Double income;

    private String password;
}
