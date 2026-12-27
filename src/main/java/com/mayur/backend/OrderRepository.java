package com.mayur.backend;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Integer> {

    List<Order> findByUserId(Integer userId);


    void delete(int id);
}