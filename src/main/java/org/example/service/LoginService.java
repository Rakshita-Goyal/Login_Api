package org.example.service;

import org.example.entity.User;
import org.example.exception.InvalidCredentialsException;
import org.example.exception.UserAlreadyExitsException;
import org.example.exception.UserNotFoundException;
import org.example.repository.LoginRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
private  final LoginRepository loginRepository;

public LoginService(LoginRepository loginRepository){
    this.loginRepository=loginRepository;
}

public void login(String username,String password){
    Optional<User>user=loginRepository.findByUsername(username);
    if(user.isEmpty())
        throw new UserNotFoundException("user not present");
   // return (user.get().getPassword().equals(password));
    if(!( passwordEncoder.matches(password,user.get().getPassword())))
        throw new InvalidCredentialsException("password is wrong ");


}

public void register(String username,String password){
    if(loginRepository.findByUsername(username).isPresent())
        throw new UserAlreadyExitsException("already present");

    User user=new User();
    user.setPassword(passwordEncoder.encode(password));
    user.setUsername(username);
    loginRepository.save(user);

}

}
