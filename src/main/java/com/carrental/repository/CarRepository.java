
package com.carrental.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.entity.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

}
