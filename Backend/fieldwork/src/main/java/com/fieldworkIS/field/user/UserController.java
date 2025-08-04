package com.fieldworkIS.field.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user/api")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/registerSupervisor")
    public User registerSupervisor(@RequestBody User user){
        return userService.registerSupervisor(user);
    }

    @PostMapping("/registerAdmin")
    public User registerAdmin(@RequestBody User user){
        return userService.registerAdmin(user);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());

            if (optionalUser.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "User not found"));
            }

            User user = optionalUser.get();

            if (user.getRole() == Role.SUPERVISOR && user.getStatus() != AccountStatus.APPROVED) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "Supervisor not yet approved"));
            }

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            user.setPassword(null); // Do not return password to frontend

            return ResponseEntity.ok(user);

        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Login failed: " + ex.getMessage()));
        }
    }

    @GetMapping("/current")
    public ResponseEntity<?> getCurrentUserDetails(Authentication authentication) {
        String username = authentication.getName();
        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        User user = optionalUser.get();
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }



    @GetMapping("/users")
    public List<User> fetchUser(){
        return userService.fetchUser();
    }

    @GetMapping("/pending_supervisor")
    public List<User> getPendingSupervisor(){
        return userService.getPendingSupervisor();
    }

    @PutMapping("/approveSupervisor/{id}")
    public ResponseEntity<?> approveSupervisor(@PathVariable Long id) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Supervisor not found"));
        }

        User user = userOptional.get();

        if (user.getRole() != Role.SUPERVISOR) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "User is not a supervisor"));
        }

        user.setStatus(AccountStatus.APPROVED);
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Supervisor approved successfully"));
    }




//    @PostMapping("/login")
//    public String login(@RequestBody User user){
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        user.getUsername(),
//                        user.getPassword()
//                )
//        );
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        return user.getUsername() + "registered successfully!";
//    }

}
