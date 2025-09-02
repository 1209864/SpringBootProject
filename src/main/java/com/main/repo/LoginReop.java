package com.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.entity.emp;
import java.util.List;


public interface LoginReop extends JpaRepository<emp,Integer>{
emp findByUsername(String username);
}
