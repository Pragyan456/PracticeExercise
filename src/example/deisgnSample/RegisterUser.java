package example.deisgnSample;

import java.util.HashMap;
import java.util.Map;

public class RegisterUser {
    /*
    Create simple app to signup and login user
    The app minimum requires:
    - password validation
    - username validation
    - error for duplicated usernames
    - error for wrong username/password
     */

    public static void main(String[] args) {
        User user = new User("user1", "password1");
        UserRepository userRepository = new InMemoryUserRepository();

        // simulate signup
        userRepository.registerUser(user);
        System.out.println("User registered successfully: " + user);

        // simulate login
        User loggedInUser = userRepository.login("user1", "password1");
        if (loggedInUser != null) {
            System.out.println("User logged in successfully: " + loggedInUser);
        } else {
            System.out.println("Invalid username or password");
        }



    }

    static class User {
        private final String username;
        private final String password;

        public User(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public boolean isValidPassword(String password) {
            // Add more complex password validation rules here
            return password.length() >= 8;
        }

        public boolean isValidUsername(String username) {
            // Add more complex username validation rules here
            return username.matches("[a-zA-Z0-9]+");
        }

        @Override
        public String toString() {
            return "User{" +
                    "username='" + username + '\'' +
                    ", password='" + password + '\'' +
                    '}';
        }

    }

    interface UserRepository {
        void registerUser(User user);

        User login(String username, String password);
    }

    static class InMemoryUserRepository implements UserRepository {
        private Map<String, User> users = new HashMap<>();

        @Override
        public void registerUser(User user) {
            if (users.containsKey(user.getUsername())) {
                System.out.println("Username already taken");
            } else {
                users.put(user.getUsername(), user);
                System.out.println("User registered: " + user.getUsername());
            }
        }

        @Override
        public User login(String username, String password) {
            User user = users.get(username);
            if (user != null && user.getPassword().equals(password)) {
                return user;
            }
            return null;
        }

    }

}
