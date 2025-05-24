package src.application.authentication;


import lombok.Data;

@Data
public class AuthenticationResponse {

    private final String accessToken;
    private final String refreshToken;
}
