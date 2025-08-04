package com.fieldworkIS.field.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerSupervisor(User user) {
        user.setFirstName(user.getFirstName());
        user.setMiddleName(user.getMiddleName());
        user.setLastName(user.getLastName());
        user.setEmail(user.getEmail());
        user.setPhone(user.getPhone());
        user.setUsername(user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.SUPERVISOR);
        user.setStatus(AccountStatus.PENDING);
        return userRepository.save(user);
    }

    public User registerAdmin(User user) {
        user.setFirstName("Is-hak");
        user.setMiddleName("Omar");
        user.setLastName("Othman");
        user.setEmail("xhaka@gmail.com");
        user.setPhone(user.getPhone());
        user.setUsername("xhaka");
        user.setPassword(passwordEncoder.encode("12345"));
        user.setRole(Role.ADMIN);
        return userRepository.save(user);
    }

    public List<User> fetchUser() {
        return userRepository.findAll();
    }

//    public long getPendingSupervisorCount() {
//        return userRepository.countByRoleAndAccountStatus(Role.SUPERVISOR,
//                AccountStatus.PENDING);
//    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }

    public List<User> getPendingSupervisor() {
        return userRepository.findPendingSupervisors();
    }
}
