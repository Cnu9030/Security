package security.demo.dto;

import java.util.Objects;

import lombok.Data;


public class SignupResponseDto {

    private String username;

    public SignupResponseDto(String username) {
        this.username = username;
    }

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Override
	public int hashCode() {
		return Objects.hash(username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SignupResponseDto other = (SignupResponseDto) obj;
		return Objects.equals(username, other.username);
	}

	@Override
	public String toString() {
		return "SignupResponseDto [username=" + username + "]";
	}

	public SignupResponseDto() {
		super();
	}
    
    
}
