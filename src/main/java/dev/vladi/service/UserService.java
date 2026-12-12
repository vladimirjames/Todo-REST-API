package dev.vladi.service;
import dev.vladi.entity.Todo;
import dev.vladi.entity.User;
import dev.vladi.repository.TodoRepository;
import dev.vladi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public User createUser(User user) {

        return userRepository.save(user);// save() -> used to create

    }

    public User getUserById(Long id) {

        return userRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found!"));

    }

}


