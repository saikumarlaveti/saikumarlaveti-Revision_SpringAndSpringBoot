
package com.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Model.UserDetails;
import com.repository.IUserDetails;

@Service
public class UserServiceIMPL implements IUserService {

    private final IUserDetails userRepo;
    private final PasswordEncoder encoder;

    public UserServiceIMPL(IUserDetails userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Override
    public String register(UserDetails details) {

        details.setPwd(encoder.encode(details.getPwd()));

        UserDetails savedUser = userRepo.save(details);

        return savedUser.getUuid() + " UserId is registered";
    }
}
