package com.betrybe.agrix.ebytr.staff.controller;

import com.betrybe.agrix.ebytr.staff.controller.dto.AuthDto;
import com.betrybe.agrix.ebytr.staff.controller.dto.PersonCreateDto;
import com.betrybe.agrix.ebytr.staff.controller.dto.PersonDto;
import com.betrybe.agrix.ebytr.staff.controller.dto.TokenDto;
import com.betrybe.agrix.ebytr.staff.service.PersonService;
import com.betrybe.agrix.ebytr.staff.service.TokenService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final TokenService tokenService;
  private final PersonService personService;

  public AuthController(AuthenticationManager authenticationManager, TokenService tokenService, PersonService personService) {
    this.authenticationManager = authenticationManager;
    this.tokenService = tokenService;
    this.personService = personService;
  }

  @PostMapping("/cadastrar")
  @ResponseStatus(HttpStatus.CREATED)
  public PersonDto createPerson(@RequestBody PersonCreateDto personCreateDto) {
    return PersonDto.fromEntity(
            personService.create(personCreateDto.toEntity()));
  }

  @PostMapping("/login")
  public TokenDto login(@RequestBody AuthDto authDto) {
    UsernamePasswordAuthenticationToken usernamePasswordAuth = new UsernamePasswordAuthenticationToken(authDto.username(), authDto.password());

    Authentication auth = authenticationManager.authenticate(usernamePasswordAuth);
    String token = tokenService.generateToken(auth.getName());
    return new TokenDto(token);
  }
}
