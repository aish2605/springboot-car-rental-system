

package com.carrental.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.carrental.entity.User;
import com.carrental.repository.UserRepository;

import jakarta.annotation.PostConstruct;
@Component
public class AdminInitialize {

 @Autowired
 private UserRepository repo;

 @PostConstruct
 public void initAdmin() {
  if(repo.findByEmail("admin@gmail.com") == null) {
   User admin = new User();
   admin.setName("Admin");
   admin.setEmail("admin@gmail.com");
   admin.setPassword("admin123");
   admin.setRole("ADMIN");
   repo.save(admin);
  }
 }
}
