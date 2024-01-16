package com.makerlink.iservice;

import com.makerlink.entities.AuthenticationRequest;
import com.makerlink.entities.AuthenticationResponse;
import com.makerlink.entities.RegisterRequest;

public interface IntAuthenticationService {

    public AuthenticationResponse register (RegisterRequest request);

    public AuthenticationResponse authenticate (AuthenticationRequest request);



}
