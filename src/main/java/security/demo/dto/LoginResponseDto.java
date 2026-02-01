package security.demo.dto;

import java.util.Objects;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class LoginResponseDto {

    private String token;

    public LoginResponseDto(String token) {
        this.token = token;
    }

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	@Override
	public int hashCode() {
		return Objects.hash(token);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LoginResponseDto other = (LoginResponseDto) obj;
		return Objects.equals(token, other.token);
	}

	@Override
	public String toString() {
		return "LoginResponseDto [token=" + token + "]";
	}

	public LoginResponseDto() {
		super();
	}
    
}
