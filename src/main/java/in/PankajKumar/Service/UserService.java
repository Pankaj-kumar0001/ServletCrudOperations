package in.PankajKumar.Service;

import in.PankajKumar.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userDB ;

    public UserService(){
        userDB = new HashMap<>();
    }


    public User createUser(User userReq) {

        userDB.put(userReq.getId(),userReq);

        return userReq;

    }

    public User getUserById(Integer id) {

        return userDB.getOrDefault(id,null);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userDB.values());
    }

    public User updateUser(User user) {

        User existingUser = userDB.get(user.getId());

        if (existingUser == null) {
            return null;
        }

        if (user.getName() != null && !user.getName().isBlank()) {
            existingUser.setName(user.getName());
        }

        if (user.getEmail() != null && !user.getEmail().isBlank()) {
            existingUser.setEmail(user.getEmail());
        }

        if (user.getMobile() != null && !user.getMobile().isBlank()) {
            existingUser.setMobile(user.getMobile());
        }

        return existingUser;
    }

}
