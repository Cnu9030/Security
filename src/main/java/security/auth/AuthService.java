package security.auth;

import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import security.dto.LoginRequestDto;
import security.dto.LoginResponseDto;
import security.dto.SignupResponseDto;
import security.entity.User;
import security.repository.AuthRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepo;
    private final AuthUtil authUtil;

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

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
