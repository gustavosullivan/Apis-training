package br.edu.atitus.api_example.services;

import br.edu.atitus.api_example.entities.UserEntity;

public class UserService {
    public UserEntity save(UserEntity user) throws Exception{
        if (user == null)
            throw new Exception("objeto Nulo");
        if (user.getName() == null || user.getName().isEmpty())
            throw  new Exception("Nome Invalido");
        if (user.getEmail() == null || user.getEmail().isEmpty())
            throw  new Exception("email Invalido");

        user.setEmail(user.getEmail().trim());
        if (user.getPassword() == null
            || user.getPassword().isEmpty()
            || user.getPassword().length() < 8)
            throw  new Exception("Senha Invalido");
        //TODO criar hash da senha

        //TODO validar permissão cadastro admins

        //TODO enviar para a camada repository
        return  user;

    }
}
