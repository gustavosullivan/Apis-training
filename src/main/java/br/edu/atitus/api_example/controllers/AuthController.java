package br.edu.atitus.api_example.controllers;

import br.edu.atitus.api_example.dtos.SignupDTO;
import br.edu.atitus.api_example.entities.TypeUser;
import br.edu.atitus.api_example.entities.UserEntity;
import br.edu.atitus.api_example.services.UserService;
import com.fasterxml.jackson.databind.util.BeanUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService service =  new UserService();
    @PostMapping("/signup")
    public ResponseEntity<UserEntity> postSignup(@RequestBody SignupDTO dto) throws Exception {
      UserEntity user = new UserEntity();
      BeanUtils.copyProperties(dto, user);
      user.setType(TypeUser.Commom);
      //TODO enviar para a camada service o user(entidade)

      service.save(user);
      return ResponseEntity.status(201).body(user);
    }
}
