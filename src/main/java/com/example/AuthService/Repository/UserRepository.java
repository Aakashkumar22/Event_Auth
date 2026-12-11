//package com.example.AuthService.Repository;
//
//
//
//import com.example.AuthService.Model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.Optional;
//
//public interface UserRepository extends JpaRepository<User, Long> {
//    Optional<User> findByEmail(String email);
//    boolean existsByEmail(String email);
//}