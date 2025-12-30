package com.example.VolunteerBackend.volunteerService;

import com.example.VolunteerBackend.Model.User;
import com.example.VolunteerBackend.volunteerRepo.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public boolean authenticate(String username, String password) {
        User user = repo.findByUsernameIgnoreCase(username);

        if (user == null) {
            System.out.println("User not found: " + username);
            return false;
        }

        System.out.println("DB Password: " + user.getPassword());
        System.out.println("Given Password: " + password);

        return user.getPassword().equals(password);
    }


    public User registerUser(User newUser) {
        if (repo.findByUsernameIgnoreCase(newUser.getUsername()) != null) {
            return null;
        }
        return repo.save(newUser);
    }
}
