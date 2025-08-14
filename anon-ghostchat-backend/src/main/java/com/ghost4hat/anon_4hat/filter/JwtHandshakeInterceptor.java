package com.ghost4hat.anon_4hat.filter;

import java.net.URI;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import com.ghost4hat.anon_4hat.entity.User;
import com.ghost4hat.anon_4hat.repo.UserRepository;
import com.ghost4hat.anon_4hat.util.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtHandshakeInterceptor implements HandshakeInterceptor {
    
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    
@Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {

        if (request instanceof ServletServerHttpRequest servletRequest) {
            URI uri = request.getURI();
            String query = uri.getQuery(); // token=...

            if (query != null && query.startsWith("token=")) {
                String token = query.substring("token=".length());
                String username = jwtUtil.extractUsername(token);
                Optional<User> userOpt = userRepository.findByUsername(username);

                if (userOpt.isPresent() && jwtUtil.isTokenValid(token, userOpt.get())) {
                    attributes.put("username", username);
                    return true;
                }
            }
        }

        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        return false;
    }
    
    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
    WebSocketHandler wsHandler, Exception exception) {
        // Do nothing
    }
}
