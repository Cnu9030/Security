package security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import security.repository.AuthRepository;

@Service
@RequiredArgsConstructor
public class customUserDetailsService implements UserDetailsService{

    private final AuthRepository authRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated method stub
        return authRepository.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User not found"));
    }

}
