package com.vynse.chatapp.repository;

import com.vynse.chatapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username);

    @Query(nativeQuery = true, value = """
        SELECT * FROM users WHERE first_name ILIKE CONCAT('%', :searchKey, '%') OR last_name ILIKE CONCAT('%', :searchKey, '%') OR username ILIKE CONCAT('%', :searchKey, '%');
    """)
    List<User> findUsersByNameOrUsername(String searchKey);

}
