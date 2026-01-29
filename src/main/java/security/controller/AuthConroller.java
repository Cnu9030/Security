package security.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import security.auth.AuthService;
import security.dto.LoginRequestDto;
import security.dto.LoginResponseDto;
import security.dto.SignupResponseDto;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthConroller {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return new ResponseEntity<LoginResponseDto>(authService.login(loginRequestDto), HttpStatus.OK);
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto){
        return new ResponseEntity<SignupResponseDto>(authService.signup(signupRequestDto), HttpStatus.CREATED);
    }

}
