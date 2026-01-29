package security.dto;

import lombok.Data;

@Data
public class SignupResponseDto {

    private String username;

    public SignupResponseDto(String username) {
        this.username = username;
    }
}
