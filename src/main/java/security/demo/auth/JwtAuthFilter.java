package security.demo.auth;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import security.demo.entity.User;
import security.demo.repository.AuthRepository;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
	
	private final AuthUtil authUtil;
	private final AuthRepository authRepo;
	private final HandlerExceptionResolver handlerResolver;
	
	
	public JwtAuthFilter(AuthUtil authUtil, AuthRepository authRepo, @Qualifier("handlerExceptionResolver") HandlerExceptionResolver handlerResolver) {
		this.authUtil = authUtil;
		this.authRepo = authRepo;
		this.handlerResolver = handlerResolver;
	}
	
	 @Override
	    protected boolean shouldNotFilter(HttpServletRequest request) {

	        String path = request.getRequestURI();

	        // Skip JWT filter for H2 Console
	        return path.startsWith("/h2-console")
	        	    || path.startsWith("/auth");

	    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			String header = request.getHeader("Authorization");
			
			if(header == null || !header.startsWith("Bearer ")) {
				filterChain.doFilter(request, response);
				return;
			}
			
			String token = header.substring(7);
			String username = authUtil.generateUsernameFromToken(token);
			
			if(SecurityContextHolder.getContext().getAuthentication() == null && username != null) {
				User user = authRepo.findByUsername(username).orElseThrow(() -> new Exception("User Not Found"));
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken= new UsernamePasswordAuthenticationToken(username,null, user.getAuthorities());
				
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
			}
			filterChain.doFilter(request, response);
		}
		catch (Exception e) {
			handlerResolver.resolveException(request, response, null, e);
		}
	}

}
