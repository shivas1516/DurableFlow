
package com.firstapplication.springservice.controllers.UserControllers;

import com.firstapplication.springservice.entities.User;
import com.firstapplication.springservice.services.UserServices.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String homePage() {
        return "Welcome!";
    }


    @PostMapping("/regiter")
    public ResponseEntity<User> createUser(@RequestBody User newUser) {
        try {
            User savedUser = userService.createNewUser(newUser);
            return ResponseEntity
                    .status((HttpStatus.CREATED))
                    .body(savedUser);
        } catch (Exception ex) {
            log.info("User creation failed. Here is the detailed message {}", ex.getMessage());
            throw ex;
        }
    }

    @GetMapping("/get-user")
    public ResponseEntity<Page<User>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<User> users = userService.getAllUsers(page, size);

        return ResponseEntity.ok(users);
    }

//
//    @PatchMapping("/role")
//    public ResponseEntity<User> updateRole(
//            @RequestParam String email,
//            @RequestParam Roles role) {
//
//        Optional<User> updatedUser =
//                userService.updateRoleByEmail(email, role);
//
//        return updatedUser
//                .map(ResponseEntity::ok)
//                .orElseGet(() ->
//                        ResponseEntity.notFound().build()
//                );
//    }
//
//    @DeleteMapping
//    public ResponseEntity<String> deleteUser(
//            @RequestParam(required = false) String email,
//            @RequestParam(required = false) UUID userId) {
//
//        int deletedRows = userService.deleteUser(email, userId);
//
//        if (deletedRows > 0) {
//            return ResponseEntity.ok("User deleted successfully.");
//        }
//
//        return ResponseEntity
//                .status(HttpStatus.NOT_FOUND)
//                .body("User not found.");
//    }
//
//
//    @GetMapping("/by-me")
//    public ResponseEntity<User> getMe(
//            @RequestParam String email) {
//        User user = userService.getUserByEmail(email);
//        return ResponseEntity.ok(user);
//    }
//
//    @GetMapping("/by-email")
//    public ResponseEntity<User> getUserByEmail(
//            @RequestParam String email) {
//
//        User user = userService.getUserByEmail(email);
//
//        return ResponseEntity.ok(user);
//    }
}
