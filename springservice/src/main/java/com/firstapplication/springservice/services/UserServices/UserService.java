package com.firstapplication.springservice.services.UserServices;

import com.firstapplication.springservice.entities.User;
import com.firstapplication.springservice.exceptions.UserAlreadyExistsException;
import com.firstapplication.springservice.repository.UserRepository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createNewUser(User user) {
        log.info("Attempting to create a new user.");

        if (userRepository.existsByUserEmail(user.getUserEmail())) {
            log.warn("Email address already exists: {}", user.getUserEmail());
            throw new UserAlreadyExistsException("Email address already registered.");
        }

        User savedUser = userRepository.save(user);

        log.info("Successfully created user with email: {}", savedUser.getUserEmail());

        return savedUser;
    }

    public Page<User> getAllUsers(int page, int size) {
        try {
            log.info("Fetching {} users in the page {}.", String.valueOf(size), String.valueOf(page));
            Pageable pageable = PageRequest.of(page, size);
            return userRepository.findAll(pageable);
        } catch (Exception e) {
            log.error("Failed to fetch {} users from in the page {}. Here is the detailed message {}.",
                    String.valueOf(size), String.valueOf(page), e.getMessage());
            throw e;
        }
    }

//    public Optional<User> getUserByEmail(String email) {
//
//        log.info("Fetching user with email: {}", email);
//
//        return userRepository.getUserByUserEmail(email)
//                .map(user -> {
//                    log.info("User found successfully with email: {}", email);
//                    return user;
//                })
//                .or(() -> {
//                    log.warn("User not found with email: {}", email);
//                    return Optional.empty();
//                });
//    }
//    @Transactional
//    public Optional<User> updateRoleByEmail(String email, Roles role) {
//        logger.info("Attempting to update user role.");
//        try {
//            User user = userRepository.findByUserEmail(email)
//                    .orElseThrow(() ->
//                            new RuntimeException("User " + email + " not found. Please check the email."));
//            logger.info("Email {} Found", email);
//            int rowsAffected = userRepository.updateRoleByEmail(email, role);
//            if (rowsAffected == 0) return Optional.empty();
//            logger.info("Successfully updated the user role into {}", role.toString());
//            return userRepository.findByUserEmail(email);
//        } catch (RuntimeException e) {
//            logger.error("Runtime Exception, User Role update failed.", e);
//            throw e;
//        } catch (Exception e) {
//            logger.error("Unknow Exception User Role update failed.", e);
//            throw e;
//        }
//    }
//
//    @Transactional
//    public int deleteUser(String email, UUID userId) {
//        logger.info("Attempting to delete the user.");
//        try {
//            if (email != null) {
//                int deletedRowCount = userRepository.deleteByUserEmail(email);
//                if (deletedRowCount == 1) {
//                    logger.info("Deletion successful.");
//                    return 1;
//                }
//                logger.info("Deletion skipped, User not found");
//            }
//            int deletedRowCount = userRepository.deleteByUserId(userId);
//            if (deletedRowCount == 1) {
//                logger.info("Deletion successful.");
//                return 1;
//            }
//            logger.info("Deletion skipped, User not found");
//            return 0;
//        } catch (RuntimeException e) {
//            logger.error("Runtime Exception, User Role update failed.", e);
//            throw e;
//        } catch (Exception e) {
//            logger.error("Unknow Exception User Role update failed.", e);
//            throw e;
//        }
//    }
//
//    public User getUserByEmail(String email) {
//        logger.info("Fetching user with email: {}", email);
//        return userRepository.getByUserEmail(email)
//                .map(user -> {
//                    logger.info("User found successfully with email: {}", email);
//                    return user;
//                })
//                .orElseThrow(() -> {
//                    logger.warn("User not found with email: {}", email);
//                    return new RuntimeException("User not found");
//                });
//    }
}
