package com.practice.userapp.repository;

import com.practice.userapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.support.JspAwareRequestContext;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
