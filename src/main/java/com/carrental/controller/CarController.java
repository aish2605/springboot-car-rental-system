package com.carrental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.entity.Car;
import com.carrental.repository.CarRepository;
@RestController
@RequestMapping("/cars")
@CrossOrigin(origins = "http://localhost:3000")
public class CarController {


@Autowired
private CarRepository repo;





@PostMapping("/add")
@PreAuthorize("hasRole('ADMIN')")
public Car addCar(@RequestBody Car car) {
    
	return repo.save(car);
}





@GetMapping
public List<Car> getAllCars() {
    return repo.findAll();
}
@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/delete/{id}")
public String deleteCar(@PathVariable Long id) {
    repo.deleteById(id);
    return "Deleted";
}


@PutMapping("/update/{id}")
public Car updateCar(@PathVariable Long id,
                     @RequestBody Car updatedCar) {

    Car car = repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Car not found"));

    car.setBrand(updatedCar.getBrand());
    car.setModel(updatedCar.getModel());
    car.setPricePerDay(updatedCar.getPricePerDay());

    return repo.save(car);
}



}