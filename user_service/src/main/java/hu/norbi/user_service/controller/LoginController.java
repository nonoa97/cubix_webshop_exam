package hu.norbi.user_service.controller;


import hu.norbi.user_service.dto.LoginDto;
import hu.norbi.user_service.security.FacebookLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tokenlib.JwtService;

@RestController
@RequiredArgsConstructor
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final FacebookLoginService facebookLoginService;
    private final JwtService jwtService;

    @PostMapping("/api/login")
    public String login(@RequestBody LoginDto loginDto) {

        UserDetails userDetails = null;
        String fbToken = loginDto.getFbToken();

        if (ObjectUtils.isEmpty(fbToken)) {

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword()));
            userDetails = (UserDetails) authentication.getPrincipal();
        }else{

            userDetails = facebookLoginService.getUserDetailsForToken(fbToken);

        }
        return "\""+ jwtService.creatJwtToken(userDetails) + "\"";
    }


}
