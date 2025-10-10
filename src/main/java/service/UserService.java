package service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public void getUserById(Long id) {
        System.out.println("its a service package:q" +
                "");
    }
}

