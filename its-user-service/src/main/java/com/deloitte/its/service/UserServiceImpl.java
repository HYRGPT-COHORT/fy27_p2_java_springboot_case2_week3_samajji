
package com.deloitte.its.service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deloitte.its.dto.IssueDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.exception.UserAlreadyExistsException;
import com.deloitte.its.exception.UserNotFoundException;
import com.deloitte.its.repository.UserRepository;

/**
 * Service implementation for user operations.
 */
@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userrepo;
    private final RestTemplate restTemplate;
    private final MessageSource messageSource;

    // constructor injection — drop the @Autowired field annotations
    public UserServiceImpl(UserRepository userrepo, RestTemplate restTemplate, MessageSource messageSource) {
        this.userrepo = userrepo;
        this.restTemplate = restTemplate;
        this.messageSource = messageSource;
    }

    @Override
    public List<User> getAllUsers() {
        return userrepo.findAll();
    }

    @Override
    public Optional<User> getUserById(int id) {
        // Bug 4 fix: findById returns Optional.empty(), never null
        User user = userrepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        messageSource.getMessage("error.user.not.found", new Object[]{id}, Locale.getDefault())));
        return Optional.of(user);
    }

    @Override
    public User getUserByEmail(String email) {
        User user = userrepo.findByEmail(email);
        if (user == null) {
            throw new UserNotFoundException(
                    messageSource.getMessage("error.user.not.found.email", new Object[]{email}, Locale.getDefault()));
        }
        return user;
    }

    @Override
    public User addUser(User user) {
        // Bug 3 fix: check by EMAIL, not by the (still-zero) id
        log.info("Adding new user with email: {}", user.getEmail());
        if (userrepo.findByEmail(user.getEmail()) != null) {
            log.warn("User registration failed: account already exists for email: {}", user.getEmail());
            throw new UserAlreadyExistsException(
                    messageSource.getMessage("error.user.already.exists", new Object[]{user.getEmail()}, Locale.getDefault()));
        }
        User savedUser = userrepo.save(user);
        log.info("User created successfully with id: {}", savedUser.getId());
        return savedUser;
    }

    @Override
    public User updateUser(User user) {
        // Bug 2 fix: to update, the user MUST exist — throw NotFound if it doesn't
        if (!userrepo.existsById(user.getId())) {
            throw new UserNotFoundException(
                    messageSource.getMessage("error.user.not.found", new Object[]{user.getId()}, Locale.getDefault()));
        }
        return userrepo.save(user);
    }

    @Override
    public void deleteUser(int id) {
        // Bug 1 fix: the check was inverted — this used to refuse to delete real users
        if (!userrepo.existsById(id)) {
            throw new UserNotFoundException(
                    messageSource.getMessage("error.user.not.found", new Object[]{id}, Locale.getDefault()));
        }
        userrepo.deleteById(id);
    }

    @Override
    public List<IssueDTO> getAllIssuesByUserId(int userId, String role) {
        role = role.toLowerCase();
        String url = "http://ITS-ISSUE-SERVICE/api/v1/issues/" + role + "/" + userId;
        ResponseEntity<List<IssueDTO>> response = restTemplate.exchange(
                url, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<IssueDTO>>() {});
        return response.getBody();
    }
}
