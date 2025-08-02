package com.example.services;
import com.example.Enums.Gender;
import com.example.Repository.UserRepository;
import com.example.models.User;
import com.example.payload.request.UserPayload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final List<User> allUsers = new ArrayList<>();
    public UserService() {
        allUsers.add(new User("Alice Johnson", "alice@example.com", "9876543210", 28, Gender.FEMALE));
        allUsers.add(new User("Bob Smith", "bob@example.com", "8765432109", 35, Gender.MALE));
        allUsers.add(new User("Charlie Lee", "charlie@example.com", "7654321098", 22, Gender.OTHER));
        allUsers.add(new User("Diana Adams", "diana@example.com", "6543210987", 30, Gender.FEMALE));
        allUsers.add(new User("Ethan Brown", "ethan@example.com", "5432109876", 40, Gender.MALE));
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User addUser(User userdata) {
        User user1 = new User();
        user1.setAge(userdata.getAge());
        user1.setName(userdata.getName());
        user1.setEmail(userdata.getEmail());
        user1.setGender(userdata.getGender());
        user1.setPhoneNo(userdata.getPhoneNo());
        try {
            User userResp = userRepository.save(userdata);
            return userResp;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }

    public Optional<User> getUserById(String userId){
        UUID id = UUID.fromString(userId);
        return userRepository.findById(id);
    }

    public String deleteUser(String ID){
        UUID id = UUID.fromString(ID);
        System.out.println(id);
        try{
            userRepository.deleteById(id);
            return "User deleted successfully";
        }catch (Exception ex){
            return "Some error occurred";
        }
    }
}
