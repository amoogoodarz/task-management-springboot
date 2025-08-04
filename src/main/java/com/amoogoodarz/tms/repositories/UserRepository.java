package com.amoogoodarz.tms.repositories;

import com.amoogoodarz.tms.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {

    List<User> findByEmail(String usersEmail);

    List<User> findAllByOrderByScore();

}
