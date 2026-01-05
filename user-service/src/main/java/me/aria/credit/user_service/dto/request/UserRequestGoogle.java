package me.aria.credit.user_service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import me.aria.credit.user_service.validation.SSN;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestGoogle {
    private String name;

    private String phoneNumber;

    private Double income;

    @SSN
    private String SSN;

    private String password;
}
