package security.demo.auth;

import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import security.demo.dto.LoginRequestDto;
import security.demo.dto.LoginResponseDto;
import security.demo.dto.SignupResponseDto;
import security.demo.entity.User;
import security.demo.repository.AuthRepository;

@Service
public class AuthService {

	@Autowired
    private AuthRepository authRepo;
	
	@Autowired
    private AuthUtil authUtil;
	
	@Autowired
    private AuthenticationManager authenticationManager;
	
	@Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        // TODO Auto-generated method stub
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateToken(user);
        return new LoginResponseDto(token);
    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        // TODO Auto-generated method stub
        Optional<User> existingUser = authRepo.findByUsername(signupRequestDto.getUsername());

        if(existingUser.isPresent()){
            throw new IllegalArgumentException("Username already exists");
        }

        User user = new User();
        user.setUsername(signupRequestDto.getUsername());
        user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));

        authRepo.save(user);

        return new SignupResponseDto(signupRequestDto.getUsername());
    }


}
