package com.sharath.springboot.repository;

import com.sharath.springboot.pojo.Wikimedia;
import org.springframework.data.jpa.repository.JpaRepository;


public interface WikimediaRepository extends JpaRepository<Wikimedia, Long> {
}