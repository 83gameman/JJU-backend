package com.co.jju.login.repository;

import com.co.jju.users.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LoginRepository extends JpaRepository<Users, Long> {

    List<Users> findByUserId(String userId);
    List<Users> findByEmail(String email);
    List<Users> findByName(String name);

    @Query("SELECT u FROM Users u WHERE u.name LIKE %:name%")
    List<Users> findByNameLike(@Param("name") String name);

    @Query("SELECT u FROM Users u WHERE u.email LIKE %:email%")
    List<Users> findByEmailLike(@Param("email") String email);

}
