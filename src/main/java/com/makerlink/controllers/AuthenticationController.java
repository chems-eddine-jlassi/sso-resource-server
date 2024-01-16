package com.makerlink.controllers;


import com.makerlink.entities.AuthenticationRequest;
import com.makerlink.entities.AuthenticationResponse;
import com.makerlink.entities.RegisterRequest;
import com.makerlink.iservice.IntAuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private  final IntAuthenticationService iService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody RegisterRequest request)
    {
        return    ResponseEntity.ok(iService.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> register( @RequestBody AuthenticationRequest request)
    {
        return    ResponseEntity.ok(iService.authenticate(request));


    }

    @GetMapping
    public ResponseEntity<String> sayHello(){
        return  ResponseEntity.ok("hello for succes");
    }



}
