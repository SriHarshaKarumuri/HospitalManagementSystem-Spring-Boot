package com.virtusa.hms.jwtservices;
//
//import java.io.Serializable;
//
public class AuthenticationResponse {



   private final String jwt;



   public String getJwt() {
        return jwt;
    }



   public AuthenticationResponse(String jwt) {



       this.jwt = jwt;
    }
    
}
