
package com.firstapplication.springservice.repository.UserRepository;

import com.firstapplication.springservice.entities.User;
import com.firstapplication.springservice.enums.Roles;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUserEmail(String userEmail);

    int deleteByUserEmail(String userEmail);

    int deleteByUserId(UUID userId);
    boolean existsByUserEmail(String email);
    Optional<User> getUserByUserEmail(String userEmail);

    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("UPDATE User u SET u.role = :role WHERE u.userEmail = :email")
    int updateRoleByEmail(@Param("email") String email, @Param("role") Roles role);

    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("UPDATE User u SET u.userEmail = :email WHERE u.userId = :userid")
    int updateEmailById(@Param("email") String email, @Param("userid") UUID userId);
}