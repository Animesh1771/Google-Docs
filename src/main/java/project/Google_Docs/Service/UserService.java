package project.Google_Docs.Service;

import project.Google_Docs.Entity.User;

public interface UserService {
    public User register(String name, String email, String rawPassword);
}
