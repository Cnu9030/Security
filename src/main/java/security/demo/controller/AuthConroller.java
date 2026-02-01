package security.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import security.demo.auth.AuthService;
import security.demo.dto.LoginRequestDto;
import security.demo.dto.LoginResponseDto;
import security.demo.dto.SignupResponseDto;

@RestController
@RequestMapping("/auth")
public class AuthConroller {

	@Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return new ResponseEntity<LoginResponseDto>(authService.login(loginRequestDto), HttpStatus.OK);
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto){
        return new ResponseEntity<SignupResponseDto>(authService.signup(signupRequestDto), HttpStatus.CREATED);
    }

}
